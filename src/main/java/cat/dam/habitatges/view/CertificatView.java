package cat.dam.habitatges.view;

import cat.dam.habitatges.model.CertificatEnergetic;

import java.time.LocalDate;

/**
 * Vista dels certificats energètics: demana les dades a l'usuari i mostra
 * els resultats.
 *
 * No accedeix mai als DAO ni a la base de dades. El controlador li demana
 * les dades, crida el DAO i li passa el resultat perquè el mostri.
 *
 * CLASSE PROPORCIONADA: no s'ha de modificar.
 *
 * Fa servir aquests getters de CertificatEnergetic:
 *   getId(), getNumeroRegistre(), getQualificacio(), getConsum(),
 *   getEmissions(), getDataEmissio(), getDataCaducitat()
 */
public class CertificatView {

    // =====================================================================
    // Demanar dades
    // =====================================================================

    public Long demanarIdHabitatge() {
        return Entrada.llegirLong("Id de l'habitatge");
    }

    public String demanarNumeroRegistre() {
        return Entrada.llegirText("Número de registre");
    }

    /**
     * Retorna el text en majúscules, però NO comprova que sigui una lletra
     * de la A a la G: aquesta validació la fa el DAO.
     */
    public String demanarQualificacio() {
        return Entrada.llegirText("Qualificació (A-G)").toUpperCase();
    }

    public double demanarConsum() {
        return Entrada.llegirDecimal("Consum (kWh/m² any)");
    }

    public double demanarEmissions() {
        return Entrada.llegirDecimal("Emissions (kg CO₂/m² any)");
    }

    public LocalDate demanarDataEmissio() {
        return Entrada.llegirData("Data d'emissió");
    }

    public LocalDate demanarDataCaducitat() {
        return Entrada.llegirData("Data de caducitat");
    }

    // =====================================================================
    // Mostrar resultats
    // =====================================================================

    /** Opció 5. */
    public void mostrarResultatRegistre(boolean correcte) {
        if (correcte) {
            mostrarMissatge("Certificat registrat.");
        } else {
            mostrarError("No s'ha registrat: l'habitatge no existeix, ja té certificat "
                    + "o la qualificació no és una lletra de la A a la G.");
        }
    }

    /** Opció 6: mostra la fitxa d'un certificat. Si és null, avisa que no n'hi ha. */
    public void mostrarCertificat(CertificatEnergetic c) {
        if (c == null) {
            mostrarError("L'habitatge no existeix o no té certificat energètic.");
            return;
        }
        System.out.println();
        linia("Id", c.getidC());
        linia("Número de registre", c.getNumeroRegistre());
        linia("Qualificació", c.getQualificacio());
        linia("Consum", String.format("%.2f kWh/m² any", c.getConsum()));
        linia("Emissions", String.format("%.2f kg CO₂/m² any", c.getEmissions()));
        linia("Data d'emissió", c.getDataEmissio());
        linia("Data de caducitat", c.getDataCaducitat());
    }

    /** Opció 7. */
    public void mostrarResultatModificacio(boolean correcte) {
        if (correcte) {
            mostrarMissatge("Qualificació modificada.");
        } else {
            mostrarError("No s'ha modificat: l'habitatge no existeix, no té certificat "
                    + "o la qualificació no és una lletra de la A a la G.");
        }
    }

    /** Opció 8. */
    public void mostrarResultatEsborrat(boolean correcte) {
        if (correcte) {
            mostrarMissatge("Certificat esborrat.");
        } else {
            mostrarError("No s'ha esborrat: l'habitatge no existeix o no té certificat.");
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
