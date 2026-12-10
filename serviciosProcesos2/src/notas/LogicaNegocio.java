package notas;

import java.util.ArrayList;

public class LogicaNegocio {

    public static String calcularMedias(ArrayList<Asignatura> asignaturas) {
        double sumaPrimero = 0;
        int contPrimero = 0;

        double sumaSegundo = 0;
        int contSegundo = 0;

        for (Asignatura a : asignaturas) {
            if (a.getCurso() == 1) {
                sumaPrimero += a.getNota();
                contPrimero++;
            } else if (a.getCurso() == 2) {
                sumaSegundo += a.getNota();
                contSegundo++;
            }
        }

        double mediaPrimero = sumaPrimero / contPrimero;
        double mediaSegundo = sumaSegundo / contSegundo;
        double mediaTotal = (sumaPrimero + sumaSegundo) / (contPrimero + contSegundo);

        String resultado = "\n======================================\n";
        resultado += "          BOLETÍN DE MEDIAS\n";
        resultado += "======================================\n";
        resultado += String.format("Media 1º DAM:      %6.2f\n", mediaPrimero);
        resultado += String.format("Media 2º DAM:      %6.2f\n", mediaSegundo);
        resultado += "--------------------------------------\n";
        resultado += String.format("MEDIA TOTAL:          %6.2f\n", mediaTotal);
        resultado += "======================================\n";

        return resultado;
    }
}