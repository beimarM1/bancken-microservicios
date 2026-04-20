package ApiGateway.controller;

import ApiGateway.client.InternalClient;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.*;
import java.nio.charset.StandardCharsets;

public class GatewayHandler implements HttpHandler {
    private InternalClient client = new InternalClient();

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        // --- CONFIGURACIÓN DE CORS (Obligatorio para HTML puro) ---
        exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type, Authorization");

        // Manejar la petición "preflight" de los navegadores
        if (exchange.getRequestMethod().equalsIgnoreCase("OPTIONS")) {
            exchange.sendResponseHeaders(204, -1);
            return;
        }

        String path = exchange.getRequestURI().getPath();
        String query = exchange.getRequestURI().getQuery();
        String method = exchange.getRequestMethod();
        String targetUrl = "";

        // --- LA SOLUCIÓN: Rescatamos todo lo que va después de "/api" ---
        // Si entra "/api/usuarios/5", subPath será "/usuarios/5"
        String subPath = path.replace("/api", "");

        // --- MAPEO DE PUERTOS (Tus puertos originales, sin tocar nada) ---
        if (path.startsWith("/api/modulos"))
            targetUrl = "http://localhost:8081" + subPath;
        else if (path.startsWith("/api/usuarios"))
            targetUrl = "http://localhost:8084" + subPath;
        else if (path.startsWith("/api/casilleros"))
            targetUrl = "http://localhost:8083" + subPath;
        else if (path.startsWith("/api/pisos"))
            targetUrl = "http://localhost:8082" + subPath;
        else if (path.startsWith("/api/reservas"))
            targetUrl = "http://localhost:8085" + subPath;

        if (query != null)
            targetUrl += "?" + query;

        try {
            // Leer el cuerpo si es POST o PUT
            String body = "";
            if ("POST".equals(method) || "PUT".equals(method)) {
                body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            }

            // Llamada genérica al cliente (Asegúrate que tu InternalClient soporte Method y
            String response = client.callService(targetUrl, method, body);

            byte[] responseBytes = response.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, responseBytes.length);

            try (OutputStream os = exchange.getResponseBody()) {
                os.write(responseBytes);
            }
        } catch (Exception e) {
            // ¡ESTA ES LA LUPA MAGICA! Imprimirá el error real en tu terminal
            e.printStackTrace();

            String error = "{\"error\": \"Servicio no disponible: " + e.getMessage() + "\"}";
            byte[] errorBytes = error.getBytes();
            exchange.sendResponseHeaders(503, errorBytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(errorBytes);
            }
        }
    }
}