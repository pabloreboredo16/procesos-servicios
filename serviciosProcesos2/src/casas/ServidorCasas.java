package casas;

import java.io.*;
import java.net.*;
import java.util.ArrayList;

public class ServidorCasas {
    @SuppressWarnings("unchecked")
    public static void main(String[] args) {

        int numeroPuerto = 6000; // Puerto

        try (ServerSocket servidor = new ServerSocket(numeroPuerto)) {
            System.out.println("Esperando al cliente...");

            try (Socket cliente = servidor.accept();

                // Se prepara un flujo de entrada para objetos con ObjectInputStream
                ObjectInputStream ois = new ObjectInputStream(cliente.getInputStream());
                // Se prepara un flujo de salida para objetos con ObjectOutputStream
                ObjectOutputStream oos = new ObjectOutputStream(cliente.getOutputStream())) {

                // Se recibe la lista de casas
                ArrayList<Casa> listaCasas = (ArrayList<Casa>) ois.readObject();
                System.out.println("Recibidas " + listaCasas.size() + " casas del cliente:");
                for (Casa c : listaCasas) {
                    System.out.println("  " + c);
                }

                // Se calcula la valoración de las casas y el total desde Logica
                String valoracion = LogicaNegocio.generarValoracionTotal(listaCasas);

                // Se envía la valoración al cliente
                oos.writeObject(valoracion);
                System.out.println("\nValoración enviada al cliente");
            }
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}