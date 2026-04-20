package ServicioUsuario.controller;

import ServicioUsuario.negocio.UsuarioN;
import ServicioUsuario.datos.entidades.*;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.sun.net.httpserver.*;
import java.io.*;
import java.lang.reflect.Type;
import java.util.Map;

public class UsuarioController {
    private UsuarioN negocio = new UsuarioN();
    private Gson gson = new Gson();

    public class UsuarioHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange ex) throws IOException {
            String method = ex.getRequestMethod();
            String res = "";
            int status = 200;

            try {
                if (method.equals("GET")) {
                    res = gson.toJson(negocio.listar());
                } else if (method.equals("POST")) {
                    String json = new String(ex.getRequestBody().readAllBytes());

                    if (ex.getRequestURI().getPath().contains("/login")) {
                        Type tipoMapaLogin = new TypeToken<Map<String, String>>() {
                        }.getType();
                        Map<String, String> creds = gson.fromJson(json, tipoMapaLogin);

                        Usuario user = negocio.login(creds.get("registro"), creds.get("password"));
                        if (user != null)
                            res = "{\"exito\":true, \"id\":" + user.getId() + ", \"rol\":\"" + user.getTipoUsuario()
                                    + "\", \"nombre\":\"" + user.getNombre() + "\"}";
                        else {
                            res = "{\"exito\":false}";
                            status = 401;
                        }
                    } else {
                        // SOLUCIÓN: Usamos TypeToken para evitar el warning del Map
                        Type tipoMapaGeneral = new TypeToken<Map<String, Object>>() {
                        }.getType();
                        Map<String, Object> map = gson.fromJson(json, tipoMapaGeneral);
                        String tipo = (String) map.get("tipoUsuario");

                        Usuario nuevo = "ESTUDIANTE".equals(tipo) ? gson.fromJson(json, Estudiante.class)
                                : gson.fromJson(json, Administrador.class);

                        res = negocio.guardarConHerencia(nuevo) ? "Creado" : "Error";
                        status = 201;
                    }
                } else if (method.equals("PUT")) {
                    String json = new String(ex.getRequestBody().readAllBytes());

                    // SOLUCIÓN: Usamos TypeToken para evitar el warning del Map
                    Type tipoMapaGeneral = new TypeToken<Map<String, Object>>() {
                    }.getType();
                    Map<String, Object> map = gson.fromJson(json, tipoMapaGeneral);
                    String tipo = (String) map.get("tipoUsuario");

                    Usuario editado = "ESTUDIANTE".equals(tipo) ? gson.fromJson(json, Estudiante.class)
                            : gson.fromJson(json, Administrador.class);

                    res = negocio.editarConHerencia(editado) ? "Actualizado" : "Error";
                } else if (method.equals("DELETE")) {
                    int id = Integer.parseInt(ex.getRequestURI().getQuery().split("=")[1]);
                    res = negocio.borrar(id) ? "Eliminado" : "Error";
                }
            } catch (Exception e) {
                res = "Error";
                status = 400;
            }

            ex.getResponseHeaders().set("Content-Type", "application/json");
            byte[] bytes = res.getBytes();
            ex.sendResponseHeaders(status, bytes.length);
            try (OutputStream os = ex.getResponseBody()) {
                os.write(bytes);
            }
        }
    }
}