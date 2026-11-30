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
            System.out.print("Número de habitaciones (o 'quit' para terminar): ");
            String entrada = sc.nextLine().trim();

            if (entrada.equalsIgnoreCase("quit")) {
                break;
            }

            try {
                int numHab = Integer.parseInt(entrada);
                if (numHab <= 0) {
                    System.out.println("El número de habitaciones debe ser positivo.");
                    continue;
                }

                int numBan;
                do {
                    System.out.print("Número de baños: ");
                    numBan = Integer.parseInt(sc.nextLine().trim());
                } while (numBan <= 0);

                System.out.print("¿Tiene trastero? (s/n): ");
                boolean tieneTrastero = sc.nextLine().equalsIgnoreCase("s");

                System.out.print("¿Tiene garaje? (s/n): ");
                boolean tieneGaraje = sc.nextLine().equalsIgnoreCase("s");

                listaCasas.add(new Casa(numHab, numBan, tieneTrastero, tieneGaraje));
                contador++;

            } catch (NumberFormatException e) {
                System.out.println("Introduce un número válido.");
            }
        }
        return listaCasas;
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

            resultado += String.format("El alquiler de la casa con %d habitaciones, %d baño, %s trastero y %s garaje vale: %d euros%n",
                    c.getNumHab(),
                    c.getNumBan(),
                    c.isTieneTrastero() ? "con" : "sin",
                    c.isTieneGaraje() ? "con" : "sin",
                    alquiler);
        }
        return resultado + "Total de los alquileres de las casas: " + total + " euros";
    }
}