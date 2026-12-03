package utilidades;
import java.util.List;
import java.util.Comparator;
public class Ordenamiento {
    // Burbuja: intercambia elementos vecinos si estan fuera de orden.
    public static <T> void burbuja(List<T> lista, Comparator<T> comparador) {
        for (int i = 0; i < lista.size() - 1; i++) {
            boolean cambio = false;
            for (int j = 0; j < lista.size() - 1 - i; j++) {
                if (comparador.compare(lista.get(j), lista.get(j + 1)) > 0) {
                    T temporal = lista.get(j);
                    lista.set(j, lista.get(j + 1)); lista.set(j + 1, temporal);
                    cambio = true;
                }
            }
            if (!cambio) break;
        }
    }
}
