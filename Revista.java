public class Revista extends Publicacion implements Prestamo {
    private int nroEdicion;

    public Revista(String codigo, String titulo, int anio, int nroEdicion) {
        super(codigo, titulo, anio);
        this.nroEdicion = nroEdicion;
    }
    @Override
    public String verDatos() {
        return "Revista: " + getTitulo() + " Edicion N° " + nroEdicion + " Año: " + getAnio();
    }
    @Override
    public String prestamo() {
        return "Prestamo por 7 dias";
    }
}
