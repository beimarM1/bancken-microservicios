

package ServicioPiso.controller;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;

public class PisoServidor {
    public static void main(String[] args) throws Exception {
        // Puerto 8082 para el microservicio de Pisos
        HttpServer server = HttpServer.create(new InetSocketAddress(8082), 0);
        
        PisoController controller = new PisoController();
        server.createContext("/pisos", controller.new PisoHandler());
        
        server.setExecutor(null);
        System.out.println("Servidor de Pisos iniciado en http://localhost:8082/pisos - PisoServidor.java:17");
        server.start();
    }
}