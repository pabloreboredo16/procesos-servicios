package casas;

import java.io.*;
import java.net.*;
import java.util.ArrayList;

public class ClienteCasas {
    public static void main(String[] args) {

        String Host = "localhost";
        int Puerto = 6000; // puerto remoto
        System.out.println("Listo para enviar al servidor...");

        try (Socket cliente = new Socket(Host, Puerto);
        
            // Se prepara un flujo de salida para objetos con ObjectOutputStream
            ObjectOutputStream oos = new ObjectOutputStream(cliente.getOutputStream());
            // Se prepara un flujo de entrada para objetos con ObjectInputStream
            ObjectInputStream ois = new ObjectInputStream(cliente.getInputStream())) {

            // Se crea la lista de casas pidiendo los datos por teclado hasta 'quit'
            ArrayList<Casa> listaCasas = Logica.crearListaCasas();

            oos.writeObject(listaCasas);
            System.out.println("\nEnvio lista de casas:");
            for (Casa c : listaCasas) {
                System.out.println("  " + c);
            }

            // Se recibe la valoración calculada por el servidor
            String valoracion = (String) ois.readObject();
            System.out.println("\nRecibo valoración del servidor:");
            System.out.println(valoracion);

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}