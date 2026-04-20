package ServicioPiso.controller;

import ServicioPiso.negocio.PisoN;
import ServicioPiso.datos.entidades.Piso;
import com.google.gson.Gson;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.*;

public class PisoController {
    private PisoN negocio = new PisoN();
    private Gson gson = new Gson();

    public class PisoHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String method = exchange.getRequestMethod();
            String response = "";
            int statusCode = 200;

            try {
                switch (method) {
                    case "GET":
                        // Devolvemos la lista de Pisos pura (con idModulo numérico)
                        response = gson.toJson(negocio.listar());
                        break;
                    case "POST":
                        Piso nuevo = gson.fromJson(new InputStreamReader(exchange.getRequestBody()), Piso.class);
                        response = negocio.guardar(nuevo) ? "Piso creado" : "Error";
                        statusCode = 201;
                        break;
                    case "PUT":
                        Piso editado = gson.fromJson(new InputStreamReader(exchange.getRequestBody()), Piso.class);
                        response = negocio.editar(editado) ? "Piso actualizado" : "Error";
                        break;
                    case "DELETE":
                        String query = exchange.getRequestURI().getQuery();
                        int id = Integer.parseInt(query.split("=")[1]);
                        response = negocio.borrar(id) ? "Piso eliminado" : "Error";
                        break;
                }
            } catch (Exception e) {
                response = "{\"error\": \"" + e.getMessage() + "\"}";
                statusCode = 400;
            }

            exchange.getResponseHeaders().set("Content-Type", "application/json");
            byte[] bytes = response.getBytes();
            exchange.sendResponseHeaders(statusCode, bytes.length);
            try (OutputStream os = exchange.getResponseBody()) { os.write(bytes); }
        }
    }
}