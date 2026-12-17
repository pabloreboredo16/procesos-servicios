package tcpHilos0;

import java.io.*;
import java.net.*;

public class Servidor {
    public static void main(String args[]) throws IOException {

        // Puerto
        int port = 6000; 

        // Tiempo maximo de espera para aceptar conexiones
        int timeoutMs = 30_000;

        try (ServerSocket servidor = new ServerSocket(port)) {
            servidor.setSoTimeout(timeoutMs);
            System.out.println("Servidor iniciado...");
            System.out.println("Tiempo de espera maxima para desconxion: " + (timeoutMs / 1000)+ " s");

            boolean activo = true;
            while (activo) {
                try {
                    Socket cliente = servidor.accept(); 
                    HiloServidor hilo = new HiloServidor(cliente);
                    hilo.start(); 

                } catch (SocketTimeoutException e) {
                    System.out.println("Tiempo de espera agotado sin nuevos clientes. Cerrando servidor...");
                    activo = false;
                }
            }
        }
        System.out.println("Servidor cerrado correctamente.");
    }
}