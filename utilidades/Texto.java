package utilidades;
import java.text.Normalizer;
import java.util.Locale;
public class Texto {
    public static String clave(String texto) {
        return Normalizer.normalize(texto.trim(), Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "").toLowerCase(Locale.ROOT);
    }
}
