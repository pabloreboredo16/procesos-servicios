package notas;

import java.io.*;
import java.net.*;
import java.util.ArrayList;

public class ServidorNotas {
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

                // Se recibe la lista de asignaturas
                ArrayList<Asignatura> listaAsignaturas = (ArrayList<Asignatura>) ois.readObject();
                System.out.println("Recibidas " + listaAsignaturas.size() + " asignaturas del cliente:");
                Asignatura.mostrarInfo(listaAsignaturas);

                // Se calcula el boletín de medias desde LogicaNegocio
                String boletin = LogicaNegocio.calcularMedias(listaAsignaturas);

                // Se envía el boletín al cliente
                dos.writeUTF(boletin);
                System.out.println("\nBoletín enviado al cliente");
            }
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}