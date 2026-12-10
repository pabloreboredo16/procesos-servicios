package productos;

import java.io.*;
import java.net.*;
import java.util.ArrayList;

public class ServidorProductos {
    @SuppressWarnings("unchecked")
    public static void main(String[] args) {

        int numeroPuerto = 6000; // Puerto

        try (ServerSocket servidor = new ServerSocket(numeroPuerto)) {
            System.out.println("Esperando al cliente...");

            try (Socket cliente = servidor.accept();

                // Se prepara un flujo de entrada para objetos con ObjectInputStream
                ObjectInputStream ois = new ObjectInputStream(cliente.getInputStream());
                // Flujo de salida de datos para enviar Strings con dataOutputStream
                DataOutputStream dos = new DataOutputStream(cliente.getOutputStream())) {

                // Se recibe la lista de productos
                ArrayList<Producto> listaProductos = (ArrayList<Producto>) ois.readObject();
                System.out.println("Recibidos " + listaProductos.size() + " productos del cliente:");
                Producto.mostrarInfo(listaProductos);

                // Se calcula el ticket con IVA desde LogicaNegocio
                String ticket = LogicaNegocio.generarTicket(listaProductos);

                // Se envía el ticket al cliente
                dos.writeUTF(ticket);
                System.out.println("\nTicket enviado al cliente");
            }
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}