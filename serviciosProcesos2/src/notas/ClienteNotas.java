package notas;

import java.io.*;
import java.net.*;
import java.util.ArrayList;
import java.util.Scanner;

public class ClienteNotas {
    public static void main(String[] args) {

        String Host = "localhost";
        int Puerto = 6000; // Puerto remoto
        System.out.println("Listo para enviar al servidor...");

        try (Socket cliente = new Socket(Host, Puerto);

            // Se prepara un flujo de salida para objetos con ObjectOutputStream
            ObjectOutputStream oos = new ObjectOutputStream(cliente.getOutputStream());
            // Flujo de entrada de datos para leer Strings con DataInputStream 
            DataInputStream dis = new DataInputStream(cliente.getInputStream());

            Scanner sc = new Scanner(System.in)) {

            // Se genera la lista de asignaturas desde la clase Asignatura
            ArrayList<Asignatura> listaAsignaturas = Asignatura.generarListaAsignaturas();

            // Se piden las notas de cada asignatura
            for (Asignatura a : listaAsignaturas) {
                a.pedirNota(sc);
            }

            // Se envía la lista de asignaturas al servidor
            System.out.println("\nEnvio lista de asignaturas:");
            Asignatura.mostrarInfo(listaAsignaturas);
            oos.writeObject(listaAsignaturas);

            // Se recibe el boletín calculado por el servidor
            String boletin = dis.readUTF();
            System.out.println("\nRecibo boletín del servidor:");
            System.out.println(boletin);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}