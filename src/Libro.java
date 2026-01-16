public class Libro {

    String titulo;
    String autor;
    int numPaginas;
    int valoracion;

    public void mostrarInfo() {
        System.out.println("El libro " + titulo + " de " + autor + " tiene " + numPaginas + " páginas. Su valoración es de: " + valoracion);
    }
}