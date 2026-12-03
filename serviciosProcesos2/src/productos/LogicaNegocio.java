package productos;

import java.util.ArrayList;

public class LogicaNegocio {

    private static final double IVA = 0.21;

    // Calcula el subtotal (precio * unidades)
    public static double calcularSubtotalProducto(Producto p) {
        return p.getPrecio() * p.getUnidades();
    }

    // Genera el ticket completo 
    public static String generarTicket(ArrayList<Producto> carrito) {
        String ticket = "TICKET DE COMPRA\n";
        double subtotal = 0;

        for (Producto p : carrito) {
            double importeLinea = calcularSubtotalProducto(p);
            subtotal += importeLinea;

            ticket += p.getNombre() + " - " + p.getUnidades() + " x " + p.getPrecio() + "$ = " + importeLinea + "$\n";
        }

        double importeIva = subtotal * IVA;
        double totalConIva = subtotal + importeIva;

        ticket += String.format("Subtotal: %.2f€\n", subtotal);
        ticket += String.format("IVA (21%%): %.2f€\n", importeIva);
        ticket += String.format("TOTAL A PAGAR: %.2f€\n", totalConIva);
        ticket += "====================================";

        return ticket;
    }
}