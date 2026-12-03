package servicios;
import modelos.*;
import utilidades.*;
import java.util.*;

public class Recomendador {

    public static class Resultado {

        public final Pelicula pelicula;
        public final double puntaje;
        public Resultado(Pelicula pelicula, double puntaje) {
             this.pelicula = pelicula; this.puntaje = puntaje; 
            }
    }

    public List<Resultado> recomendar(List<Pelicula> peliculas, Preferencias pref) {
        List<Resultado> resultados = new ArrayList<>();
        for (Pelicula p : peliculas) {
            if (!Texto.clave(pref.genero).equals("todos") && !Texto.clave(p.getGenero()).equals(Texto.clave(pref.genero))) continue;
            if (p.getAnio() < pref.anioMinimo || p.getCalificacion() < pref.calificacionMinima) continue;
            // 60% coincidencia de genero, 30% nota, 10% cumplimiento del anio.
            double puntaje = 60 + p.getCalificacion() * 3 + 10;
            resultados.add(new Resultado(p, puntaje));
        }
        Ordenamiento.burbuja(resultados, Comparator.comparingDouble((Resultado r) -> r.puntaje).reversed()
                .thenComparing(Comparator.comparingInt((Resultado r) -> r.pelicula.getAnio()).reversed())
                .thenComparing(r -> r.pelicula.getNombre()));
        return resultados;
    }
    
    public List<Resultado> top5(List<Pelicula> peliculas, Preferencias pref) {
        
        List<Resultado> resultados = recomendar(peliculas, pref);
        return new ArrayList<>(resultados.subList(0, Math.min(5, resultados.size())));
    }
}
