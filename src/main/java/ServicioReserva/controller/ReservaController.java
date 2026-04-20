package ServicioReserva.controller;

import ServicioReserva.negocio.ReservaN;
import ServicioReserva.datos.entidades.Reserva;
import com.google.gson.Gson;
import com.sun.net.httpserver.*;
import java.io.*;

public class ReservaController implements HttpHandler {
    private ReservaN negocio = new ReservaN();
    private Gson gson = new Gson();

    @Override
    public void handle(HttpExchange ex) throws IOException {
        String method = ex.getRequestMethod();
        String res = "";
        int code = 200;

        try {
            if (method.equals("GET")) {
                res = gson.toJson(negocio.listar());
            } else if (method.equals("POST")) {
                // 1. Leemos el cuerpo con UTF-8
                InputStreamReader reader = new InputStreamReader(ex.getRequestBody(), "UTF-8");
                Reserva nueva = gson.fromJson(reader, Reserva.class);
    
                // 🚩 LOG DE DIAGNÓSTICO
                System.out.println("NUEVA RESERVA RECIBIDA - ReservaController.java:28");
                System.out.println("Estudiante ID: - ReservaController.java:29" + nueva.getIdEstudiante());
                System.out.println("Admin ID: - ReservaController.java:30" + nueva.getIdAdministrador());
                System.out.println("Estado: - ReservaController.java:31" + nueva.getEstado());
    
                res = negocio.guardar(nueva) ? "Reserva registrada" : "Error";
                code = 201;
            } else if (method.equals("PUT")) {
                Reserva editada = gson.fromJson(new InputStreamReader(ex.getRequestBody(), "UTF-8"), Reserva.class);
                res = negocio.editar(editada) ? "Reserva actualizada" : "Error";
            } else if (method.equals("DELETE")) {
                int id = Integer.parseInt(ex.getRequestURI().getQuery().split("=")[1]);
                res = negocio.borrar(id) ? "Reserva eliminada" : "Error";
            }
        } catch (Exception e) {
            e.printStackTrace(); // Para ver el error real en consola
            res = "Error: " + e.getMessage();
            code = 400;
        }

        ex.getResponseHeaders().set("Content-Type", "application/json");
        byte[] bytes = res.getBytes("UTF-8");
        ex.sendResponseHeaders(code, bytes.length);
        try (OutputStream os = ex.getResponseBody()) {
            os.write(bytes);
        }
    }
}