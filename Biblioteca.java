public class Biblioteca {
    public void ordenarPorAnio(Publicacion[] lista) {
        for (int i = 0; i < lista.length - 1; i++) {
            for (int j = 0; j < lista.length - i - 1; j++) {
                if (lista[j].getAnio() < lista[j + 1].getAnio()) {
                    Publicacion temp = lista[j];
                    lista[j] = lista[j + 1];
                    lista[j + 1] = temp;
                }
            }
        }
    }
    public Publicacion buscarPorTitulo(Publicacion[] lista, String titulo) throws NoEncontrada {
        for (Publicacion p : lista) {
            if (p.getTitulo().equalsIgnoreCase(titulo)) {
                return p;
            }
        }
        throw new NoEncontrada("No se encontro la publicacion con ese titulo");
    }
}
