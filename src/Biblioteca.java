import java.util.Arrays;

public class Biblioteca {
    private String nombre;
    int contador;
    int[] libros;
    Libro libro;

    public Biblioteca(String nombre) {
        this.nombre = nombre;
    }

    public Biblioteca(String nombre, int libros) {
        setNombre(nombre);
        setLibros(libros);
    }

    public Biblioteca(String nombre, int libros, String titulo) {
        setNombre(nombre);
        setLibros(libros);
        setLibro(titulo);
    }

    public int[] getLibros() {
        return libros;
    }

    public void setLibros(int libros) {
        contador = 0;
        this.libros = new int[]{libros};
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(String titulo) {
        if (contador<libros.length){
            this.libro = new Libro(titulo);
            contador++;
        }else {
            throw new IllegalArgumentException("sin espacio para mas libros");
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Biblioteca{" +
                "nombre='" + nombre + '\'' +
                ", contador=" + contador +
                ", libros=" + Arrays.toString(libros) +
                ", libro=" + libro +
                '}';
    }
}
