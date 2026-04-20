package Orquestador;

import ApiGateway.controller.GatewayServidor;
import ServicioModulo.controller.ModuloServidor;
import ServicioUsuario.controller.UsuarioServidor;
import ServicioCasillero.controller.CasilleroServidor;
import ServicioPiso.controller.PisoServidor;
import ServicioReserva.controller.ReservaServidor;

public class SistemaCompleto { 
    public static void main(String[] args) {
        System.out.println("================================================= - SistemaCompleto.java:12");
        System.out.println("INICIANDO ARQUITECTURA SEGURIA (MULTITHREAD) - SistemaCompleto.java:13");
        System.out.println("================================================= - SistemaCompleto.java:14");

        // Usamos Hilos (Threads) para levantar cada servidor en paralelo
        // Así ninguno bloquea al otro y todos escuchan en sus propios puertos

        new Thread(() -> {
            try {
                ModuloServidor.main(args);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();

        new Thread(() -> {
            try {
                PisoServidor.main(args);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();

        new Thread(() -> {
            try {
                CasilleroServidor.main(args);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();

        new Thread(() -> {
            try {
                UsuarioServidor.main(args);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();

        new Thread(() -> {
            try {
                ReservaServidor.main(args);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();

        new Thread(() -> {
            try {
                GatewayServidor.main(args);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();

        System.out.println("Todos los nodos de la red han sido inicializados. - SistemaCompleto.java:67");
        System.out
                .println("El sistema está listo para recibir peticiones en el puerto 8080.");
    }
}