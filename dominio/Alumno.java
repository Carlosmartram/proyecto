package dominio;

public class Alumno {

    private final String nombre;
    private final double nota;

    public Alumno(String nombre, double nota) {
        this.nombre = nombre;
        this.nota = nota;
    }

    public String getNombre() { return nombre; }
    public double getNota() { return nota; }

    @Override
    public String toString() {
        return "Alumno{" + "nombre='" + nombre + '\'' + ", nota=" + nota + '}';
    }
}
