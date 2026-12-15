package tcpHilos0;

import java.io.*;
import java.net.*;

public class HiloServidor extends Thread {

    BufferedReader fentrada;
    PrintWriter fsalida;
    Socket socket = null;

    public HiloServidor(Socket s) throws IOException { 
        socket = s;
        // Se crean flujos de entrada y salida
        fsalida = new PrintWriter(socket.getOutputStream(), true);
        fentrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
    }

    // Tarea a realizar con el cliente
    public void run() { 
        String cadena = "";
        try {
            while (!cadena.trim().equals("*")) {
                System.out.println("COMUNICO CON: " + socket.toString());
                cadena = fentrada.readLine(); 
                if (cadena != null) {
                    fsalida.println(cadena.trim().toUpperCase());
                }
            } 

            System.out.println("FIN CON: " + socket.toString());
            fsalida.close();
            fentrada.close();
            socket.close();
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
