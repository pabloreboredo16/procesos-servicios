package socketObjetosTCP2;

import java.util.ArrayList;
import java.util.Scanner;

public class LogicaNegocio {

    public static void modificarPersona(Persona p) {
        p.setNombre(p.getNombre().toUpperCase());
        p.setEdad(p.getEdad() + 10);
    }

    public static ArrayList<Persona> crearListaPersonas() {
        ArrayList<Persona> lista = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int contador = 1;

        while (true) {
            System.out.println("\nPersona " + contador);
            System.out.print("Nombre ('quit' para terminar): ");
            String nombre = sc.nextLine();

            if (nombre.trim().equalsIgnoreCase("quit")) {
                break;
            }

            System.out.print("Edad: ");
            int edad = Integer.parseInt(sc.nextLine());

            lista.add(new Persona(nombre, edad));
            contador++;
        }
        return lista;
    }
}