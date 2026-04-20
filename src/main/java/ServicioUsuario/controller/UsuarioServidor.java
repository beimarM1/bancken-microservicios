package ServicioUsuario.controller;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;

public class UsuarioServidor {
    public static void main(String[] args) throws Exception {
        // MUY IMPORTANTE: Puerto 8084
        HttpServer server = HttpServer.create(new InetSocketAddress(8084), 0);
        UsuarioController controller = new UsuarioController();
        server.createContext("/usuarios", controller.new UsuarioHandler());
        server.setExecutor(null);
        System.out.println("Servidor de Usuarios corriendo en http://localhost:8084/usuarios - UsuarioServidor.java:13");
        server.start();
    }
}