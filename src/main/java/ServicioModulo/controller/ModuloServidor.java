package ServicioModulo.controller;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;

public class ModuloServidor {
    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(8081), 0);
        ModuloController controller = new ModuloController();
        server.createContext("/modulos", controller.new ModuloHandler());
        server.setExecutor(null);
        System.out.println("Servidor de Modulos iniciado en puerto 8081 - ModuloServidor.java:12");
        server.start();
    }
}