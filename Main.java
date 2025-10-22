public class Main {
    public static void main(String[] args) {
        Libro l1 = new Libro("L01", "El Quijote", 2005, "Cervantes");
        Revista r1 = new Revista("R01", "Nat Geo", 2021, 150);
        Libro l2 = new Libro("L02", "1984", 1949, "Orwell");

        Publicacion[] lista = {l1, r1, l2};

        System.out.println(" Publicaciones ");
        for (Publicacion p : lista) {
            System.out.println(p.verDatos());
            if (p instanceof Prestamo) {
                System.out.println(((Prestamo)p).prestamo());
            }
            System.out.println();
        }
        Biblioteca b = new Biblioteca();
        b.ordenarPorAnio(lista);

        System.out.println(" Ordenadas por año");
        for (Publicacion p : lista) {
            System.out.println(p.verDatos());
        } try {
            Publicacion encontrada = b.buscarPorTitulo(lista, "1984");
            System.out.println("\nEncontrada: " + encontrada.verDatos());
        } catch (NoEncontrada e) {
            System.out.println(e.getMessage());
        }
        Usuario u1 = new Usuario("Juan", new Publicacion[]{l1, r1});
        u1.mostrarPrestamos();
    }
}
