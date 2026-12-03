package servicios;
import modelos.Pelicula;
import estructuras.ArbolPeliculas;
import utilidades.Texto;
import java.util.*;

public class GestorPeliculas {

    private final List<Pelicula> lista = new ArrayList<>();
    private final Map<String, Pelicula> indice = new HashMap<>();
    private final ArbolPeliculas arbol = new ArbolPeliculas();

    public boolean registrar(Pelicula p) {

        String clave = Texto.clave(p.getNombre());

        if (indice.containsKey(clave)) 

            return false;
            lista.add(p); 
            indice.put(clave, p); 
            arbol.insertar(p); 
            return true;
        }

    public List<Pelicula> todas() {
         return new ArrayList<>(lista); 
        }
    
    public Pelicula buscarExacta(String nombre) { 
        return indice.get(Texto.clave(nombre));
     }

    public List<Pelicula> buscar(String nombre) {

        Pelicula exacta = buscarExacta(nombre);

        if (exacta != null) return List.of(exacta);
        List<Pelicula> resultado = new ArrayList<>();
        
        for (Pelicula p : lista)
            if (Texto.clave(p.getNombre()).contains(Texto.clave(nombre))) resultado.add(p);
        return resultado;
    }

    public List<Pelicula> filtrarGenero(String genero) {

        List<Pelicula> resultado = new ArrayList<>();
        for (Pelicula p : lista)
            if (Texto.clave(p.getGenero()).equals(Texto.clave(genero))) resultado.add(p);
        return resultado;
    }
    public List<Pelicula> ordenarCalificacion() { return arbol.descendente(); }
}
