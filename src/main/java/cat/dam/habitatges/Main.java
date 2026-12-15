package cat.dam.habitatges;

import cat.dam.habitatges.model.Habitatge;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
//Entity Manager Factory-> crear Entity manager-> guardar , buscar, modificar en las entidades
//Las entidades de las tablas de SQL, gestiona modelos, e info en las tablas gestionando modelos
//entity son los modelos
//ORM -- Mapping Object Relacionals
//Entity Manager-> permite hacer metodos de getTransaction, persist-> persistencia de datos, repositorios
import jakarta.persistence.Persistence;
import jakarta.persistence.PersistenceException;


public class Main {
    public static void main(String[] args) {
        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory("habitatgesPU");
             EntityManager em = emf.createEntityManager()) {

            //creem l'objecte
            Habitatge h = new Habitatge("9872023VH5797S0001WX","Carrer de Mallorca, 245, 3r 2a",
                        "Barcelona", 85.5,3,1978,0,null);

            try {
            //obrim el contexte de persistència
                em.getTransaction().begin();
                //empezar la transaccion
                em.persist(h);
                //guardar la habitacion en local
                em.getTransaction().commit();
            } catch (RuntimeException rex) {
                //preguntem si la transacció està activa per fer el rollback
                if (em.getTransaction().isActive()) {
                    em.getTransaction().rollback();
                }
                throw rex;
            }
        } catch (PersistenceException e) {
        //sols mostro el missatge, compte! que són excepcions unchecked
            System.err.println("Error de persistència: " + e.getMessage());
        }
    }
}
