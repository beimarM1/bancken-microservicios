package ServicioCasillero.controller;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;

public class CasilleroServidor {
    public static void main(String[] args) throws Exception {
        // Puerto 8084 para Casilleros
        HttpServer server = HttpServer.create(new InetSocketAddress(8083), 0);
        
        CasilleroController controller = new CasilleroController();
        
        // La ruta será http://localhost:8083/casilleros
        server.createContext("/casilleros", controller.new CasilleroHandler());
        
        server.setExecutor(null);
        System.out.println("Microservicio Casilleros - CasilleroServidor.java:17");
        System.out.println("Corriendo en http://localhost:8083/casilleros - CasilleroServidor.java:18");
        server.start();
    }
}