package tcpHilos0;

import java.io.*;
import java.net.*;

public class Servidor {
    public static void main(String args[]) throws IOException {

        ServerSocket servidor;
        servidor = new ServerSocket(6000);
        System.out.println("Servidor iniciado...");

        while (true) {

            Socket cliente = new Socket();
            cliente = servidor.accept(); // Esperando cliente
            HiloServidor hilo = new HiloServidor(cliente);
            hilo.start(); // Se crea un hilo para atender al cliente
        }
    }
}