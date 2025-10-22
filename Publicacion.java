public class Publicacion {
    private String codigo;
    private String titulo;
    private int anio;

    public Publicacion(String codigo, String titulo, int anio) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.anio = anio;
    }
    public String getCodigo() { return codigo; }
    public String getTitulo() { return titulo; }
    public int getAnio() { return anio; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setAnio(int anio) { this.anio = anio; }

    public String verDatos() {
        return "Publicacion " + codigo + " - " + titulo + " Año: " + anio;
    }
}
