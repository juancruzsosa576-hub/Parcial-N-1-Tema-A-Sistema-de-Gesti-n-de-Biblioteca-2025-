public class Libro extends Publicacion implements Prestamo {
    private String autor;

    public Libro(String codigo, String titulo, int anio, String autor) {
        super(codigo, titulo, anio);
        this.autor = autor;
    }
    public String getAutor() { return autor; }

 @Override
    public String verDatos() {
        return "Libro: " + getTitulo() + " Autor: " + autor + " Año: " + getAnio();
    }    @Override
    public String prestamo() {
        return "Prestamo por 13dias";
    }
}
