package modelos;
public class Preferencias {
    public final String genero;
    public final int anioMinimo;
    public final double calificacionMinima;
    public Preferencias(String genero, int anioMinimo, double calificacionMinima) {
        if (genero.isBlank() || anioMinimo < 0 || !Double.isFinite(calificacionMinima)
                || calificacionMinima < 0 || calificacionMinima > 10)
            throw new IllegalArgumentException("Preferencias invalidas.");
        this.genero = genero; this.anioMinimo = anioMinimo; this.calificacionMinima = calificacionMinima;
    }
}
