package ServicioCasillero.controller;

import ServicioCasillero.negocio.CasilleroN;
import ServicioCasillero.datos.entidades.Casillero;
import com.google.gson.Gson;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.*;

public class CasilleroController {
    private CasilleroN negocio = new CasilleroN();
    private Gson gson = new Gson();

    public class CasilleroHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String method = exchange.getRequestMethod();
            String response = "";
            int statusCode = 200;

            try {
                switch (method) {
                    case "GET":
                        // CAMBIO CLAVE: Ya no usamos listarTodo() (que buscaba en otros MS)
                        // Ahora devolvemos la lista simple de Casilleros.
                        response = gson.toJson(negocio.listar());
                        break;

                    case "POST":
                        // GSON usará los setters de tu nueva clase Casillero para poblar el objeto
                        Casillero nuevo = gson.fromJson(new InputStreamReader(exchange.getRequestBody()),
                                Casillero.class);
                        response = negocio.guardar(nuevo) ? "Casillero creado" : "Error";
                        statusCode = 201;
                        break;

                    case "PUT":
                        InputStreamReader reader = new InputStreamReader(exchange.getRequestBody(), "UTF-8");
                        Casillero editado = gson.fromJson(reader, Casillero.class);

                        // Si el idPiso es 0, asumimos que es una actualización rápida de estado desde
                        // JS
                        if (editado.getIdPiso() == 0 && editado.getNumero() == null) {
                            System.out.println("Actualización rápida de estado: - CasilleroController.java:44"
                                    + editado.getId() + " -> " + editado.getEstado());
                            response = negocio.cambiarEstado(editado.getId(), editado.getEstado())
                                    ? "Estado actualizado"
                                    : "Error";
                        } else {
                            // Si trae todos los datos, es una edición normal de la tabla
                            response = negocio.editar(editado) ? "Casillero actualizado completo" : "Error";
                        }
                        break;

                    case "DELETE":
                        String query = exchange.getRequestURI().getQuery();
                        if (query != null && query.contains("id=")) {
                            int id = Integer.parseInt(query.split("=")[1]);
                            response = negocio.borrar(id) ? "Casillero eliminado" : "Error";
                        } else {
                            throw new Exception("ID requerido");
                        }
                        break;

                    default:
                        statusCode = 405;
                        response = "Método no permitido";
                }
            } catch (Exception e) {
                // Útil para ver qué falló en la consola de VS Code durante la defensa
                e.printStackTrace();
                response = "{\"error\": \"" + e.getMessage() + "\"}";
                statusCode = 400;
            }

            // Enviar respuesta siempre como JSON
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            byte[] bytes = response.getBytes();
            exchange.sendResponseHeaders(statusCode, bytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(bytes);
            }
        }
    }
}