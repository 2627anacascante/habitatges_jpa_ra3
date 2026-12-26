package cat.dam.habitatges;

import cat.dam.habitatges.controlador.CertificatController;
import cat.dam.habitatges.controlador.HabitatgeController;
import cat.dam.habitatges.dao.CertificatsDAO;
import cat.dam.habitatges.dao.HabitatgesDAO;
import cat.dam.habitatges.view.CertificatView;
import cat.dam.habitatges.view.HabitatgeView;
import cat.dam.habitatges.view.MenuView;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.PersistenceException;

/**
 * Punt d'entrada de l'aplicació.
 *
 * - Crea l'EntityManagerFactory UNA SOLA VEGADA en arrencar i la tanca en
 *   sortir (try-with-resources).
 * - Crea els DAO, les vistes i els controladors, i els connecta.
 * - Mostra el menú i crida el mètode del controlador de cada opció.
 * - Si una opció llança una excepció, la mostra i torna al menú:
 *   el programa no s'atura per cap error.
 *
 * CLASSE PROPORCIONADA: no s'ha de modificar.
 */
public class App {

    public static void main(String[] args) {
        MenuView menu = new MenuView();

        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory("habitatgesPU")) {

            // Tots els DAO comparteixen la mateixa factory
            HabitatgeController habitatges =
                    new HabitatgeController(new HabitatgeView(), new HabitatgesDAO(emf));
            CertificatController certificats =
                    new CertificatController(new CertificatView(), new CertificatsDAO(emf));

            int opcio;
            do {
                menu.mostrarMenu();
                opcio = menu.llegirOpcio();
                try {
                    switch (opcio) {
                        case 1 -> habitatges.afegir();
                        case 2 -> habitatges.consultar();
                        case 3 -> habitatges.modificar();
                        case 4 -> habitatges.esborrar();
                        case 5 -> certificats.registrar();
                        case 6 -> certificats.consultar();
                        case 7 -> certificats.modificarQualificacio();
                        case 8 -> certificats.esborrar();
                        case 0 -> menu.mostrarMissatge("Fins aviat!");
                        default -> menu.mostrarError("Opció no vàlida.");
                    }
                } catch (RuntimeException e) {
                    menu.mostrarExcepcio(e);
                }
            } while (opcio != 0);

        } catch (PersistenceException e) {
            // Error en crear la factory: persistence.xml, connexió, mapatge...
            menu.mostrarError("No s'ha pogut iniciar la unitat de persistència 'habitatgesPU'.");
            menu.mostrarExcepcio(e);
        }
    }
}

