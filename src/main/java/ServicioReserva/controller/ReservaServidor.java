package ServicioReserva.controller;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;

public class ReservaServidor {
    public static void main(String[] args) {
        try {
            // Se define el puerto 8087 para este microservicio
            int puerto = 8085;
            HttpServer server = HttpServer.create(new InetSocketAddress(puerto), 0);
            
            // Instanciar el controlador y registrar el manejador (Handler)
            ReservaController controller = new ReservaController();
            server.createContext("/reservas", controller);
            
            server.setExecutor(null); // Usar el ejecutor por defecto
            System.out.println("========================================== - ReservaServidor.java:18");
            System.out.println("Microservicio Reservas Iniciado - ReservaServidor.java:19");
            System.out.println("Puerto: - ReservaServidor.java:20" + puerto);
            System.out.println("URL: http://localhost:8085/reservas - ReservaServidor.java:21");
            System.out.println("========================================== - ReservaServidor.java:22");
            server.start();
            
        } catch (Exception e) {
            System.err.println("Error al iniciar el servidor: - ReservaServidor.java:26" + e.getMessage());
            e.printStackTrace();
        }
    }
}