package cat.dam.habitatges.view;

/**
 * Vista del menú principal i dels missatges generals de l'aplicació.
 *
 * CLASSE PROPORCIONADA: no s'ha de modificar a menys que vulgueu fer un canvi específic.
 */
public class MenuView {

    public void mostrarMenu() {
        System.out.println();
        System.out.println("--- HABITATGES ---");
        System.out.println("1. Afegir habitatge");
        System.out.println("2. Consultar habitatge");
        System.out.println("3. Modificar habitatge (habitacions i superfície)");
        System.out.println("4. Esborrar habitatge");
        System.out.println("--- CERTIFICATS ---");
        System.out.println("5. Registrar certificat a un habitatge");
        System.out.println("6. Consultar certificat d'un habitatge");
        System.out.println("7. Modificar qualificació del certificat");
        System.out.println("8. Esborrar certificat d'un habitatge");
        System.out.println("0. Sortir");
    }

    /** Llegeix l'opció del menú. Si l'entrada de teclat s'ha tancat, retorna 0 (sortir). */
    public int llegirOpcio() {
        while (true) {
            String linia = Entrada.llegirLinia("Opció: ");
            if (linia == null) {
                return 0;
            }
            try {
                return Integer.parseInt(linia.trim());
            } catch (NumberFormatException e) {
                mostrarError("Escriu el número d'una opció.");
            }
        }
    }

    public void mostrarMissatge(String missatge) {
        System.out.println(missatge);
    }

    public void mostrarError(String missatge) {
        System.out.println("ERROR: " + missatge);
    }

    /**
     * Mostra una excepció de manera llegible. Les excepcions de JPA embolcallen
     * l'error real de la base de dades (per exemple, una clau única repetida),
     * per això també es mostra la causa original.
     */
    public void mostrarExcepcio(Exception e) {
        Throwable arrel = e;
        while (arrel.getCause() != null && arrel.getCause() != arrel) {
            arrel = arrel.getCause();
        }
        mostrarError("L'operació no s'ha pogut completar.");
        System.out.println("  " + e.getClass().getSimpleName() + ": " + e.getMessage());
        if (arrel != e) {
            System.out.println("  Causa: " + arrel.getMessage());
        }
    }
}

