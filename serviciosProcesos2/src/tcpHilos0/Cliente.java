package tcpHilos0;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) {

        String host = "localhost"; // Host
        int port = 6000; // Puerto

        try (Socket cliente = new Socket(host, port);
            PrintWriter fsalida = new PrintWriter(cliente.getOutputStream(), true);
            BufferedReader fentrada = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
            Scanner sc = new Scanner(System.in)) {

            String mensaje = "";
            while (!mensaje.trim().equals("*")) {
                System.out.print("Escribe un mensaje para el servidor (* para salir): ");
                mensaje = sc.nextLine();

                fsalida.println(mensaje);
                String eco = fentrada.readLine();
                System.out.println("Recibiendo del SERVIDOR: " + eco);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}