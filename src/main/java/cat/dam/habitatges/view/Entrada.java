package cat.dam.habitatges.view;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

/**
 * Lectura de dades per teclat, compartida per totes les vistes.
 *
 * Hi ha un únic BufferedReader per a tota l'aplicació. No es tanca mai,
 * perquè tancar-lo tancaria també System.in.
 *
 * Tots els mètodes tornen a preguntar fins que el valor és vàlid.
 *
 * CLASSE PROPORCIONADA: no cal fer cap modificació.
 */
public final class Entrada {

    private static final BufferedReader LECTOR = new BufferedReader(new InputStreamReader(System.in));

    private Entrada() {
    }

    /** Llegeix un text que no pot quedar buit. */
    public static String llegirText(String etiqueta) {
        while (true) {
            String linia = llegirObligatoria(etiqueta);
            if (!linia.isBlank()) {
                return linia.trim();
            }
            avis("Aquest camp no pot quedar buit.");
        }
    }

    /** Llegeix un nombre enter. */
    public static int llegirEnter(String etiqueta) {
        while (true) {
            try {
                return Integer.parseInt(llegirObligatoria(etiqueta).trim());
            } catch (NumberFormatException e) {
                avis("Cal un nombre enter.");
            }
        }
    }

    /** Llegeix un nombre enter llarg (per als id). */
    public static Long llegirLong(String etiqueta) {
        while (true) {
            try {
                return Long.parseLong(llegirObligatoria(etiqueta).trim());
            } catch (NumberFormatException e) {
                avis("Cal un nombre enter.");
            }
        }
    }

    /** Llegeix un nombre decimal. Accepta el punt i la coma (85.5 o 85,5). */
    public static double llegirDecimal(String etiqueta) {
        while (true) {
            try {
                return Double.parseDouble(llegirObligatoria(etiqueta).trim().replace(',', '.'));
            } catch (NumberFormatException e) {
                avis("Cal un nombre (per exemple, 85.5).");
            }
        }
    }

    /** Llegeix una data amb el format AAAA-MM-DD i la converteix amb LocalDate.parse(...). */
    public static LocalDate llegirData(String etiqueta) {
        while (true) {
            try {
                return LocalDate.parse(llegirObligatoria(etiqueta + " (AAAA-MM-DD)").trim());
            } catch (DateTimeParseException e) {
                avis("La data ha de tenir el format AAAA-MM-DD (per exemple, 2026-03-15).");
            }
        }
    }

    /**
     * Llegeix una línia tal com s'ha escrit.
     * Retorna null si l'entrada de teclat s'ha tancat.
     * Només el fa servir MenuView.
     */
    static String llegirLinia(String etiqueta) {
        System.out.print(etiqueta);
        try {
            return LECTOR.readLine();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    /** Llegeix una línia i falla si l'entrada de teclat s'ha tancat. */
    private static String llegirObligatoria(String etiqueta) {
        String linia = llegirLinia(etiqueta + ": ");
        if (linia == null) {
            throw new IllegalStateException("S'ha tancat l'entrada de teclat.");
        }
        return linia;
    }

    private static void avis(String missatge) {
        System.out.println("ERROR: " + missatge);
    }
}