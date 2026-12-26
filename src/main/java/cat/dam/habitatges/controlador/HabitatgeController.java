package cat.dam.habitatges.controlador;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import cat.dam.habitatges.dao.HabitatgesDAO;
import cat.dam.habitatges.view.HabitatgeView;

public class HabitatgeController {
    
    public void controladorHabitatge(int opcio) {
        // Aquí puedes implementar la lógica del controlador para manejar las operaciones relacionadas con Habitatge
        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory("habitatgesPU");
        EntityManager em = emf.createEntityManager()){
        HabitatgesDAO hdao = new HabitatgesDAO(em);
        HabitatgeView hView = new HabitatgeView();
        switch (opcio){
//El controlador recibe el objeto DAO y la VISTA
            case 1:
                // Lógica para insertar un nuevo Habitatge
                System.out.println("afegir");

                break;
            case 2:
                // Lógica para buscar un Habitatge por ID
                System.out.println("consultar");
                break;
            case 3:
                // Lógica para actualizar un Habitatge existente
                System.out.println("modificar");

                break;
            case 4:
                // Lógica para eliminar un Habitatge por ID
                System.out.println("esborrar");
                break;
            default:
                System.out.println("Opció no vàlida");
        }
    }
}
}
