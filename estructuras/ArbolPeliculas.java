package estructuras;
import modelos.Pelicula;
import java.util.ArrayList;
import java.util.List;

// Arbol binario de busqueda ordenado por calificacion.
public class ArbolPeliculas {

    private static class Nodo {
        double clave;
        List<Pelicula> peliculas = new ArrayList<>();
        Nodo izquierdo, derecho;

        Nodo(Pelicula p) { 
            clave = p.getCalificacion(); peliculas.add(p); 
        }
    }

    private Nodo raiz;

    public void insertar(Pelicula p) {
         raiz = insertar(raiz, p); 
        }

    private Nodo insertar(Nodo n, Pelicula p) {

        if (n == null) 
            return new Nodo(p);

        if (p.getCalificacion() < n.clave)
             n.izquierdo = insertar(n.izquierdo, p);

        else if (p.getCalificacion() > n.clave) 
            n.derecho = insertar(n.derecho, p);

        else 
            n.peliculas.add(p); // Conserva peliculas con la misma nota.

        return n;
    }

    public List<Pelicula> descendente() {

        List<Pelicula> resultado = new ArrayList<>();
        recorrer(raiz, resultado); return resultado;
    }

    private void recorrer(Nodo n, List<Pelicula> resultado) {

        if (n == null) 
            return;
        recorrer(n.derecho, resultado);
        resultado.addAll(n.peliculas);
        recorrer(n.izquierdo, resultado);
    }
}
