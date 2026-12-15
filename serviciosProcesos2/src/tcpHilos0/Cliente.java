package tcpHilos0;

import java.io.*;
import java.net.*;

public class Cliente {
    public static void main(String[] args) throws IOException {

        String Host = "localhost";
        int Puerto = 6000; // puerto remoto
        Socket Cliente = new Socket(Host, Puerto);

        // Crear flujo salida
        PrintWriter fsalida = new PrintWriter(Cliente.getOutputStream(), true);
        // Crear flujo entrada
        BufferedReader fentrada = new BufferedReader(new InputStreamReader(Cliente.getInputStream()));

        // Flujo entrada estandar
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        String cadena, eco = "";

        System.out.print("Introduce cadena: ");
        cadena = in.readLine(); 

        while (cadena != null) {
            fsalida.println(cadena); // Envío cadena al servidor
            eco = fentrada.readLine(); // Recibo cadena del servidor
            System.out.println("  =>ECO: " + eco);
            System.out.print("Introduce cadena: ");
            cadena = in.readLine(); 
        }

        // Cerrar flujos y sockets
        fsalida.close();
        fentrada.close();
        System.out.println("Fin del envío... ");
        in.close();
        Cliente.close();
    }
}