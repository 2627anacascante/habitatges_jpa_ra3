package cat.dam.habitatges.controller;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import cat.dam.habitatges.dao.HabitatgeDAO;

public class HabitatgeController {
    
    public void controladorHabitatge(int opcio) {
        // Aquí puedes implementar la lógica del controlador para manejar las operaciones relacionadas con Habitatge

        switch (opcio){
//El controlador recibe el objeto DAO y la VISTA
            case 1:
                // Lógica para insertar un nuevo Habitatge

                break;
            case 2:
                // Lógica para buscar un Habitatge por ID
                break;
            case 3:
                // Lógica para actualizar un Habitatge existente
                break;
            case 4:
                // Lógica para eliminar un Habitatge por ID
                break;
            default:
                System.out.println("Opció no vàlida");
        }
    }
}
