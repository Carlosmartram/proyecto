package aplicacion;

import dominio.Alumno;
import excepcion.ErrorFicheroNotasException;
import excepcion.NotaInvalidaRuntimeException;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GestorNotas {

    public void guardarAlumnos(List<Alumno> alumnos, String nombreFichero)
            throws ErrorFicheroNotasException {

        try (PrintWriter pw = new PrintWriter(new FileWriter(nombreFichero))) {
            for (Alumno a : alumnos) {
                pw.println(a.getNombre() + "," + a.getNota());
            }
        } catch (IOException e) {
            throw new ErrorFicheroNotasException(
                    "Error de I/O al guardar el fichero: " + nombreFichero, e);
        }
    }

    public List<Alumno> cargarAlumnos(String nombreFichero)
            throws ErrorFicheroNotasException {

        List<Alumno> alumnos = new ArrayList<>();
        String linea;

        try (BufferedReader br = new BufferedReader(new FileReader(nombreFichero))) {

            while ((linea = br.readLine()) != null) {
                try {
                    String[] partes = linea.split(",");
                    if (partes.length < 2)
                        throw new IllegalArgumentException("Formato incorrecto");

                    String nombre = partes[0].trim();
                    double nota = Double.parseDouble(partes[1].trim());

                    if (nota < 0 || nota > 10)
                        throw new NotaInvalidaRuntimeException("Nota fuera de rango: " + nota);

                    alumnos.add(new Alumno(nombre, nota));

                } catch (Exception e) {
                    System.err.println("ERROR en la línea: '" + linea + "'. Se ignorará. Causa: " + e.getMessage());
                }
            }

            if (alumnos.isEmpty()) {
                throw new ErrorFicheroNotasException("El fichero está vacío o sin alumnos válidos.");
            }

            return alumnos;

        } catch (IOException e) {
            throw new ErrorFicheroNotasException(
                    "Error de I/O al cargar el fichero: " + nombreFichero, e);
        }
    }

    public void eliminarFichero(String nombreFichero)
            throws ErrorFicheroNotasException {

        File f = new File(nombreFichero);

        if (!f.delete()) {
            throw new ErrorFicheroNotasException(
                    "No se pudo eliminar el fichero: " + nombreFichero);
        }
    }
}
