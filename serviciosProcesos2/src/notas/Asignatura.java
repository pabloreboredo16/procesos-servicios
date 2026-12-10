package notas;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Scanner;

public class Asignatura implements Serializable {

    String nombre;
    int curso;
    double nota;

    public Asignatura(String nombre, int curso) {
        this.nombre = nombre;
        this.curso = curso;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getCurso() { return curso; }
    public void setCurso(int curso) { this.curso = curso; }

    public double getNota() { return nota; }
    public void setNota(double nota) { this.nota = nota; }

    public void pedirNota(Scanner sc) {
        double valor = -1;
        boolean valido = false;

        while (!valido) {
            System.out.print("Introduce nota para " + nombre + " (" + curso + "º DAM) [0-10]: ");
            String entrada = sc.nextLine().replace(",", "."); 

            try {
                valor = Double.parseDouble(entrada);
                if (valor >= 0 && valor <= 10) {
                    valido = true;
                } else {
                    System.out.println("Error: la nota debe estar entre 0 y 10.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: introduce un número válido.");
            }
        }
        this.nota = valor;
    }

    public static ArrayList<Asignatura> generarListaAsignaturas() {
        ArrayList<Asignatura> lista = new ArrayList<>();

        // 1º DAM
        lista.add(new Asignatura("Programación", 1));
        lista.add(new Asignatura("Lenguajes de Marcas", 1));
        lista.add(new Asignatura("Bases de Datos", 1));
        lista.add(new Asignatura("Sistemas Informáticos", 1));
        lista.add(new Asignatura("Sostenibilidad", 1));
        lista.add(new Asignatura("Entornos de Desarrollo", 1));
        lista.add(new Asignatura("IPE I", 1));
        lista.add(new Asignatura("Inglés I", 1));
        // 2º DAM
        lista.add(new Asignatura("Acceso a Datos", 2));
        lista.add(new Asignatura("Digitalización", 2));
        lista.add(new Asignatura("Desarrollo de Interfaces", 2));
        lista.add(new Asignatura("Sistemas de Gestión Empresarial", 2));
        lista.add(new Asignatura("Programación Multimedia", 2));
        lista.add(new Asignatura("Programación de Servicios y Procesos", 2));
        lista.add(new Asignatura("Afondamento", 2));
        lista.add(new Asignatura("IPE II", 2));
        lista.add(new Asignatura("Inglés II", 2));

        return lista;
    }

    public static void mostrarInfo(ArrayList<Asignatura> lista) {
        lista.forEach(a -> System.out.println(a.toString()));
    }

    @Override
    public String toString() {
        return curso + "º DAM - " + nombre + ": " + nota;
    }

}
