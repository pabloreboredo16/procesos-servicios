package casas;

import java.util.ArrayList;
import java.util.Scanner;

public class LogicaNegocio {

    private static final int PRECIO_HABITACION = 250;
    private static final int PRECIO_BANO = 100;
    private static final int PRECIO_TRASTERO = 125;
    private static final int PRECIO_GARAJE = 200;

    public static ArrayList<Casa> crearListaCasas() {
        ArrayList<Casa> listaCasas = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int contador = 1;

        while (true) {
            System.out.println("\nCasa " + contador);
            System.out.print("¿Añadir casa? (Enter para seguir / 'quit' para terminar): ");
            if (sc.nextLine().trim().equalsIgnoreCase("quit")) {
                break;
            }

            System.out.println("Introduce el numero de habitaciones");
            int numHab = pedirEntero(sc);
            
            System.out.println("Introduce el numero de baños");
            int numBan = pedirEntero(sc);

            System.out.print("¿Tiene trastero? (s/x): ");
            boolean tieneTrastero = sc.nextLine().trim().equalsIgnoreCase("s");

            System.out.print("¿Tiene garaje? (s/x): ");
            boolean tieneGaraje = sc.nextLine().trim().equalsIgnoreCase("s");

            listaCasas.add(new Casa(numHab, numBan, tieneTrastero, tieneGaraje));
            contador++;
        }
        return listaCasas;
    }

    private static int pedirEntero(Scanner sc) {
        while (true) {
            try {
                int num = Integer.parseInt(sc.nextLine().trim());
                if (num > 0) return num;
            } catch (NumberFormatException e) {
            }
            System.out.println("Introduce un número válido.");
        }
    }

    // Metodo servidor para calcular el alquiler
    public static int calcularAlquiler(Casa c) {
        int precioHabitaciones = c.getNumHab() * PRECIO_HABITACION;
        int precioBanos = c.getNumBan() * PRECIO_BANO;
        int precioTrastero = c.isTieneTrastero() ? PRECIO_TRASTERO : 0;
        int precioGaraje = c.isTieneGaraje() ? PRECIO_GARAJE : 0;

        return precioHabitaciones + precioBanos + precioTrastero + precioGaraje;
    }

    // Metodo servidor para generar valoracion
    public static String generarValoracionTotal(ArrayList<Casa> listaCasas) {
        String resultado = "";
        int total = 0;

        for (Casa c : listaCasas) {
            int alquiler = calcularAlquiler(c);
            total += alquiler;

            String trastero = c.isTieneTrastero() ? "con" : "sin";
            String garaje = c.isTieneGaraje() ? "con" : "sin";

            resultado += "El alquiler de la casa con " + c.getNumHab() + " habitaciones, "
                    + c.getNumBan() + " baños, " + trastero + " trastero y "
                    + garaje + " garaje vale: " + alquiler + "$\n";
        }
        return resultado + "Total de los alquileres de las casas: " + total + "$";
    }
}