package cat.dam.habitatges.view;

import cat.dam.habitatges.model.CertificatEnergetic;
import cat.dam.habitatges.model.Habitatge;

import java.util.List;

/**
 * Vista dels habitatges: demana les dades a l'usuari i mostra els resultats.
 *
 * No accedeix mai als DAO ni a la base de dades. El controlador li demana
 * les dades, crida el DAO i li passa el resultat perquè el mostri.
 *
 * CLASSE PROPORCIONADA: no s'ha de modificar.
 *
 * Fa servir aquests getters de les entitats:
 *   Habitatge: getId(), getReferenciaCadastral(), getAdreca(), getPoblacio(),
 *              getSuperficie(), getHabitacions(), getAnyConstruccio(),
 *              getAntiguitat(), getCertificat()
 *   CertificatEnergetic: getNumeroRegistre(), getQualificacio()
 */
public class HabitatgeView {

    // =====================================================================
    // Demanar dades
    // =====================================================================

    public Long demanarId() {
        return Entrada.llegirLong("Id de l'habitatge");
    }

    public String demanarReferenciaCadastral() {
        return Entrada.llegirText("Referència cadastral");
    }

    public String demanarAdreca() {
        return Entrada.llegirText("Adreça (carrer, número, pis i porta)");
    }

    public String demanarPoblacio() {
        return Entrada.llegirText("Població");
    }

    public double demanarSuperficie() {
        return Entrada.llegirDecimal("Superfície (m²)");
    }

    public int demanarHabitacions() {
        return Entrada.llegirEnter("Habitacions");
    }

    public int demanarAnyConstruccio() {
        return Entrada.llegirEnter("Any de construcció");
    }

    // =====================================================================
    // Mostrar resultats
    // =====================================================================

    /** Opció 1: confirma l'alta i mostra l'id que ha assignat la base de dades. */
    public void mostrarHabitatgeAfegit(Habitatge h) {
        mostrarMissatge("Habitatge afegit amb l'id " + h.getId() + ".");
    }

    /** Opció 2: mostra la fitxa d'un habitatge. Si és null, avisa que no existeix. */
    public void mostrarHabitatge(Habitatge h) {
        if (h == null) {
            mostrarError("No existeix cap habitatge amb aquest id.");
            return;
        }
        System.out.println();
        linia("Id", h.getId());
        linia("Referència cadastral", h.getReferenciaCadastral());
        linia("Adreça", h.getAdreca());
        linia("Població", h.getPoblacio());
        linia("Superfície", String.format("%.2f m²", h.getSuperficie()));
        linia("Habitacions", h.getHabitacions());
        linia("Any de construcció", h.getAnyConstruccio());
        linia("Antiguitat", h.getAntiguitat() + " anys");
        CertificatEnergetic c = h.getIdCertificat();
        if (c == null) {
            linia("Certificat", "no en té");
        } else {
            linia("Certificat", c.getQualificacio() + " (registre " + c.getNumeroRegistre() + ")");
        }
    }

    /** Opció 3. */
    public void mostrarResultatModificacio(boolean correcte) {
        if (correcte) {
            mostrarMissatge("Habitatge modificat.");
        } else {
            mostrarError("No existeix cap habitatge amb aquest id.");
        }
    }

    /** Opció 4. */
    public void mostrarResultatEsborrat(boolean correcte) {
        if (correcte) {
            mostrarMissatge("Habitatge esborrat (i el seu certificat, si en tenia).");
        } else {
            mostrarError("No existeix cap habitatge amb aquest id.");
        }
    }

    // =====================================================================
    // Missatges generals
    // =====================================================================

    public void mostrarMissatge(String missatge) {
        System.out.println(missatge);
    }

    public void mostrarError(String missatge) {
        System.out.println("ERROR: " + missatge);
    }

    private void linia(String etiqueta, Object valor) {
        System.out.printf("%-22s %s%n", etiqueta + ":", valor);
    }
}
