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
            // Flujo de entrada de datos para leer Strings con DataInputStream 
            DataInputStream dis = new DataInputStream(cliente.getInputStream())) {

            // Se genera la lista de productos aleatoria desde la clase Producto
            ArrayList<Producto> listaProductos = Producto.generarCarritoCompra();

            // Se envía la lista de productos al servidor
            System.out.println("\nEnvio lista de productos:");
            Producto.mostrarInfo(listaProductos);
            oos.writeObject(listaProductos);

            // Se recibe el ticket calculado por el servidor
            String ticket = dis.readUTF();
            System.out.println("\nRecibo ticket del servidor:");
            System.out.println(ticket);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}