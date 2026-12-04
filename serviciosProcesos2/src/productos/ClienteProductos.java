package productos;

import java.io.*;
import java.net.*;
import java.util.ArrayList;

public class ClienteProductos {
    public static void main(String[] args) {

        String Host = "localhost";
        int Puerto = 6000; // Puerto remoto
        System.out.println("Listo para enviar al servidor...");

        try (Socket cliente = new Socket(Host, Puerto);

            // Se prepara un flujo de salida para objetos con ObjectOutputStream
            ObjectOutputStream oos = new ObjectOutputStream(cliente.getOutputStream());
            // Se prepara un flujo de entrada para objetos con ObjectInputStream
            ObjectInputStream ois = new ObjectInputStream(cliente.getInputStream())) {

            // Se genera la lista de productos aleatoria desde la clase Producto
            ArrayList<Producto> listaProductos = Producto.generarCarritoCompra();

            System.out.println("\nEnvio lista de productos:");
            Producto.mostrarInfo(listaProductos);
            oos.writeObject(listaProductos);

            // Se recibe el ticket calculado por el servidor
            String ticket = (String) ois.readObject();
            System.out.println("\nRecibo ticket del servidor:");
            System.out.println(ticket);

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}