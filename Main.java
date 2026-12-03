import modelos.*;
import servicios.*;
import java.util.*;

public class Main {
    private static final Scanner entrada = new Scanner(System.in);
    private static final GestorPeliculas gestor = new GestorPeliculas();
    private static final Recomendador recomendador = new Recomendador();
    private static Preferencias preferencias;
    public static void main(String[] args) {
        cargarDatos();
        while (true) {
            System.out.println("\n=== RECOMENDADOR DE PELICULAS - GRUPO 11 ===");
            System.out.println("1. Registrar pelicula\n2. Mostrar todas\n3. Buscar por nombre\n4. Filtrar por genero\n5. Ordenar por calificacion\n6. Ingresar preferencias\n7. Recomendar peliculas\n8. Mostrar TOP 5\n9. Salir");
            if (!entrada.hasNextLine()) return;
            try {
                switch (entero("Seleccione una opcion: ", 1, 9)) {
                    case 1 -> registrar();
                    case 2 -> mostrar(gestor.todas());
                    case 3 -> mostrar(gestor.buscar(texto("Nombre: ")));
                    case 4 -> mostrar(gestor.filtrarGenero(texto("Genero: ")));
                    case 5 -> mostrar(gestor.ordenarCalificacion());
                    case 6 -> configurar();
                    case 7 -> recomendar(false);
                    case 8 -> recomendar(true);
                    case 9 -> { System.out.println("Hasta pronto."); return; }
                }
            } catch (NoSuchElementException e) { return; }
        }
    }
    private static void registrar() {
        String nombre = texto("Nombre: ");
        String genero = texto("Genero: ");
        int duracion = entero("Duracion en minutos: ", 1, 10000);
        double nota = decimal("Calificacion (0-10): ");
        int anio = entero("Anio: ", 1888, 2100);
        System.out.println(gestor.registrar(new Pelicula(nombre, genero, duracion, nota, anio))
                ? "Pelicula registrada." : "Ya existe una pelicula con ese nombre.");
    }
    private static void configurar() {
        preferencias = new Preferencias(texto("Genero favorito (o todos): "),
                entero("Anio minimo (0 = cualquiera): ", 0, 2100), decimal("Calificacion minima (0-10): "));
        System.out.println("Preferencias guardadas.");
    }
    private static void recomendar(boolean top) {
        if (preferencias == null) configurar();
        List<Recomendador.Resultado> resultados = top ? recomendador.top5(gestor.todas(), preferencias)
                : recomendador.recomendar(gestor.todas(), preferencias);
        if (resultados.isEmpty()) System.out.println("No hay coincidencias. Cambie sus preferencias en la opcion 6.");
        int posicion = 1;
        for (Recomendador.Resultado r : resultados)
            System.out.printf("%d. %s | Puntaje: %.1f/100%n", posicion++, r.pelicula, r.puntaje);
    }
    private static void mostrar(List<Pelicula> peliculas) {
        if (peliculas.isEmpty()) System.out.println("No se encontraron peliculas.");
        for (Pelicula p : peliculas) System.out.println(p);
    }
    private static String texto(String mensaje) {
        while (true) {
            System.out.print(mensaje); String valor = entrada.nextLine().trim();
            if (!valor.isEmpty()) return valor;
            System.out.println("Ingrese un texto valido.");
        }
    }
    private static int entero(String mensaje, int min, int max) {
        while (true) {
            try { int n = Integer.parseInt(texto(mensaje)); if (n >= min && n <= max) return n; }
            catch (NumberFormatException e) { /* Reintentar */ }
            System.out.println("Ingrese un entero entre " + min + " y " + max);
        }
    }
    private static double decimal(String mensaje) {
        while (true) {
            try { double n = Double.parseDouble(texto(mensaje).replace(',', '.')); if (Double.isFinite(n) && n >= 0 && n <= 10) return n; }
            catch (NumberFormatException e) { /* Reintentar */ }
            System.out.println("Ingrese una nota entre 0 y 10.");
        }
    }
    private static void cargarDatos() {
        gestor.registrar(new Pelicula("Interestelar", "Ciencia ficcion", 169, 9.0, 2014));
        gestor.registrar(new Pelicula("Avatar", "Ciencia ficcion", 162, 8.5, 2009));
        gestor.registrar(new Pelicula("Titanic", "Romance", 194, 9.1, 1997));
        gestor.registrar(new Pelicula("Avengers: Endgame", "Accion", 181, 8.8, 2019));
        gestor.registrar(new Pelicula("John Wick", "Accion", 101, 8.7, 2014));
        gestor.registrar(new Pelicula("Mad Max: Fury Road", "Accion", 120, 8.6, 2015));
        gestor.registrar(new Pelicula("Gladiador", "Accion", 155, 8.9, 2000));
        gestor.registrar(new Pelicula("Mision Imposible: Fallout", "Accion", 147, 8.5, 2018));
        gestor.registrar(new Pelicula("Top Gun: Maverick", "Accion", 130, 9.0, 2022));
        gestor.registrar(new Pelicula("The Dark Knight", "Accion", 152, 9.4, 2008));
        gestor.registrar(new Pelicula("John Wick 4", "Accion", 169, 8.7, 2023));
        gestor.registrar(new Pelicula("Coco", "Animacion", 105, 8.9, 2017));
    }
}
