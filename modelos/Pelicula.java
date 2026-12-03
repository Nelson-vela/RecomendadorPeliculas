package modelos;

public class Pelicula {
    private final String nombre, genero;
    private final int duracion, anio;
    private final double calificacion;

    public Pelicula(String nombre, String genero, int duracion, double calificacion, int anio) {
        if (nombre.isBlank() || genero.isBlank() || duracion <= 0 || anio <= 0
                || !Double.isFinite(calificacion) || calificacion < 0 || calificacion > 10)
            throw new IllegalArgumentException("Datos de pelicula invalidos.");
        this.nombre = nombre.trim(); this.genero = genero.trim();
        this.duracion = duracion; this.calificacion = calificacion; this.anio = anio;
    }
    public String getNombre() { 
        return nombre; 
    }

    public String getGenero() {
         return genero; 
    }

    public int getDuracion() { 
        return duracion;
    }

    public int getAnio() {
         return anio; 
    }
    public double getCalificacion() { 
        return calificacion; 
    
    }
    @Override public String toString() {
        return String.format("%-27s | %-16s | %3d min | %4.1f/10 | %d", nombre, genero, duracion, calificacion, anio);
    }
}
