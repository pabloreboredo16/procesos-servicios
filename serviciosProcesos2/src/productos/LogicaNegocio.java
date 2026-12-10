package productos;

import java.util.ArrayList;

public class LogicaNegocio {

    private static final double IVA = 0.21;

    // Calcula el subtotal (precio * unidades)
    public static double calcularSubtotalProducto(Producto p) {
        return p.getPrecio() * p.getUnidades();
    }

    // Genera el ticket completo 
    // Genera el ticket completo 
    public static String generarTicket(ArrayList<Producto> carrito) {
        String ticket = "\n======================================\n";
        ticket += "             SUPERMERCADO\n";
        ticket += "======================================\n";
        double subtotal = 0;

        for (Producto p : carrito) {
            double importeLinea = calcularSubtotalProducto(p);
            subtotal += importeLinea;

            ticket += p.getNombre() + "\n";
            ticket += String.format("   %d uds x %6.2f$      = %8.2f$\n",
                p.getUnidades(), p.getPrecio(), importeLinea);
        }

        double importeIva = subtotal * IVA;
        double totalConIva = subtotal + importeIva;

        ticket += "--------------------------------------\n";
        ticket += String.format("Subtotal:                 %8.2f$\n", subtotal);
        ticket += String.format("IVA (21%%):                %8.2f$\n", importeIva);
        ticket += "--------------------------------------\n";
        ticket += String.format("TOTAL A PAGAR:            %8.2f$\n", totalConIva);
        ticket += "======================================\n";

        return ticket;
    }
}