package ServicioModulo.controller;

import ServicioModulo.negocio.ModuloN;
import ServicioModulo.datos.entidades.Modulo;
import com.google.gson.Gson;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.*;

public class ModuloController {
    private ModuloN negocio = new ModuloN();
    private Gson gson = new Gson();

    public class ModuloHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {

            // 1. CONFIGURACIÓN GLOBAL DE CORS (Obligatorio para Frontend y Postman)
            exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
            exchange.getResponseHeaders().set("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
            exchange.getResponseHeaders().set("Access-Control-Allow-Headers", "Content-Type, Authorization");

            String method = exchange.getRequestMethod();

            // 2. INTERCEPTAR PETICIÓN 'OPTIONS' (Pre-flight)
            // Esto evita el error 405 cuando el navegador pregunta si puede hacer un PUT
            if ("OPTIONS".equalsIgnoreCase(method)) {
                exchange.sendResponseHeaders(204, -1); // 204: No Content (Aprobado)
                return; // Cortamos la ejecución aquí
            }

            String response = "";
            int statusCode = 200;

            try {
                switch (method) {
                    case "GET":
                        response = gson.toJson(negocio.listar());
                        break;

                    case "POST":
                        Modulo nuevo = gson.fromJson(new InputStreamReader(exchange.getRequestBody()), Modulo.class);
                        response = negocio.guardar(nuevo) ? "Módulo creado exitosamente" : "Error al crear módulo";
                        statusCode = 201; // 201: Created
                        break;

                    case "PUT":
                        // IMPORTANTE: El JSON debe tener exactamente las llaves "id" y "nombre"
                        Modulo editado = gson.fromJson(new InputStreamReader(exchange.getRequestBody()), Modulo.class);
                        response = negocio.editar(editado) ? "Módulo actualizado exitosamente"
                                : "Error al actualizar módulo";
                        break;

                    case "DELETE":
                        // Formato esperado: /modulos?id=1
                        String query = exchange.getRequestURI().getQuery();
                        if (query != null && query.contains("id=")) {
                            int id = Integer.parseInt(query.split("id=")[1]);
                            response = negocio.borrar(id) ? "Módulo eliminado exitosamente"
                                    : "Error al eliminar módulo (¿existe el ID?)";
                        } else {
                            throw new IllegalArgumentException("Falta el parámetro 'id' en la URL");
                        }
                        break;

                    default:
                        // Si llega un método raro (PATCH, HEAD, etc.)
                        statusCode = 405;
                        response = "Método HTTP no soportado: " + method;
                        break;
                }
            } catch (Exception e) {
                // Imprimimos el error en la consola de Java para depurar si algo falla
                System.err.println("Error en ModuloController: - ModuloController.java:74" + e.getMessage());
                response = "Error interno del servidor: " + e.getMessage();
                statusCode = 400; // 400: Bad Request
            }

            // 3. ENVIAR LA RESPUESTA FINAL
            exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");

            // Usamos UTF-8 para que las tildes ("Módulo") no salgan con símbolos raros en
            // la web
            byte[] bytes = response.getBytes("UTF-8");
            exchange.sendResponseHeaders(statusCode, bytes.length);

            try (OutputStream os = exchange.getResponseBody()) {
                os.write(bytes);
            }
        }
    }
}