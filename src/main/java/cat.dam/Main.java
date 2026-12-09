package cat.dam

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Persistence;


public class Main {
        try(
EntityManagerFactory eaf = Persistence.createEntityManagerFactory("habitatgesPU");  
EntityManager em = eaf.createEntityManager()){

}  try{
    Habitatge h = new Habitatge("XYZ", "c/carrer", "");
    em.getTransaction();
    em.persist(h);
    em.getTransaction().commit();
}catch (RuntimeException rte){
    em.getTransaction.rollback();
}
}


