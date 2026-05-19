package cz.uhk.fim.pro1.stringOperations;
import java.text.Normalizer;
import java.util.regex.Pattern;

public class stringOperations {

    // hodne jednoduchy regex, neresi vsechny pripady ale na ucely cviceni staci
    private static final Pattern EMAIL_RE = Pattern.compile("^[A-Za-z0-9._-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    public static String removeDiacritics(String text) {
        if (text == null) return null;

        String normalized = Normalizer.normalize(text, Normalizer.Form.NFD);

        Pattern pattern = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");

        return pattern.matcher(normalized).replaceAll("");
    }

    public static boolean jeEmail(String text) {
        if (text == null) return false;
        return EMAIL_RE.matcher(text.trim()).matches();
    }

    public static boolean jeNeprazdne(String text) {
        return text != null && !text.trim().isEmpty();
    }
}
