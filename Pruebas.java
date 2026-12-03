import modelos.*;
import servicios.*;
public class Pruebas {
    private static void verificar(boolean ok, String mensaje) {
        if (!ok) throw new AssertionError(mensaje);
        System.out.println("OK: " + mensaje);
    }
    public static void main(String[] args) {
        GestorPeliculas g = new GestorPeliculas();
        Recomendador r = new Recomendador();
        for (int i = 0; i < 7; i++) g.registrar(new Pelicula("Pelicula " + i, "Accion", 100, 8 + i % 3 * 0.5, 2020 + i));
        g.registrar(new Pelicula("Drama", "Drama", 100, 10, 2024));
        verificar(g.todas().size() == 8, "Registro");
        verificar(!g.registrar(new Pelicula("PELÍCULA 0", "Accion", 100, 9, 2020)), "Duplicados");
        verificar(g.buscarExacta("PELÍCULA 0") != null, "Busqueda hash");
        verificar(g.buscar("Pelicula").size() == 7, "Busqueda parcial");
        verificar(g.filtrarGenero("Acción").size() == 7, "Filtro");
        var orden = g.ordenarCalificacion();
        boolean correcto = orden.size() == 8;
        for (int i = 1; i < orden.size(); i++) correcto &= orden.get(i-1).getCalificacion() >= orden.get(i).getCalificacion();
        verificar(correcto, "Orden del arbol y notas repetidas");
        var pref = new Preferencias("Accion", 2020, 8);
        verificar(r.recomendar(g.todas(), pref).size() == 7, "Recomendaciones");
        var top = r.top5(g.todas(), pref);
        verificar(top.size() == 5 && top.get(0).puntaje >= top.get(4).puntaje, "Top 5");
        verificar(r.top5(g.todas(), new Preferencias("Terror", 0, 0)).isEmpty(), "Sin coincidencias");
    }
}
