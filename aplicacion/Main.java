package aplicacion;

import dominio.Alumno;
import excepcion.ErrorFicheroNotasException;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        String FICHERO_PRUEBA = "notas_test.txt";
        GestorNotas gestor = new GestorNotas();

        List<Alumno> listaInicial = Arrays.asList(
            new Alumno("Juan", 7.5),
            new Alumno("Ana", 9.25),
            new Alumno("Roberto", 3.0),
            new Alumno("Pedro", 12.0)
        );

        try {
            gestor.guardarAlumnos(listaInicial, FICHERO_PRUEBA);

            try (PrintWriter pw = new PrintWriter(new FileWriter(FICHERO_PRUEBA, true))) {
                pw.println("Maria Lopez,nota_invalida");
            }

        } catch (IOException | ErrorFicheroNotasException e) {
            System.err.println(e.getMessage());
            return;
        }

        try {
            List<Alumno> cargados = gestor.cargarAlumnos(FICHERO_PRUEBA);
            cargados.forEach(System.out::println);

        } catch (ErrorFicheroNotasException e) {
            System.err.println(e.getMessage());
        }

        try {
            gestor.eliminarFichero(FICHERO_PRUEBA);
            System.out.println("Fichero eliminado.");

        } catch (ErrorFicheroNotasException e) {
            System.err.println(e.getMessage());
        }
    }
}
