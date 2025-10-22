public class Usuario {
    private String nombre;
    private Publicacion[] lista;
    public Usuario(String nombre, Publicacion[] lista) {
        this.nombre = nombre;
        this.lista = lista;
    }
    public void mostrarPrestamos() {
        System.out.println("Préstamos de " + nombre + ":");
        for (Publicacion p : lista) {
            System.out.println(" " + p.getTitulo());
        }
    }
}
