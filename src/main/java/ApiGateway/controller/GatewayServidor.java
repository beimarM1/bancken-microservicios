package ApiGateway.controller;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;

public class GatewayServidor {
    public static void main(String[] args) throws Exception {
        // PUERTO 8080 - El único que ve el Cliente
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/api", new GatewayHandler());
        server.setExecutor(null);
        System.out.println("API GATEWAY iniciado en puerto 8080... - GatewayServidor.java:12");
        System.out.println("Ruteando peticiones a los puertos 80818085 - GatewayServidor.java:13");
        server.start();
    }
}