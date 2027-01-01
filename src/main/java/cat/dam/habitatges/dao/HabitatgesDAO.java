package cat.dam.habitatges.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import cat.dam.habitatges.model.CertificatEnergetic;
import cat.dam.habitatges.model.Habitatge;
import jakarta.persistence.PersistenceException;

import java.time.LocalDate;
import java.util.Optional;


public class HabitatgesDAO {


     //Entity manager sera 1 parametro que se inyectara en la clase y permitira hacer el persist, el find, y los metodos q actuan sobre la entidad

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("habitatgesPU");
    private EntityManager em = emf.createEntityManager();



    public HabitatgesDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }


    //metode inserir
    public void inserir(Habitatge h){
        try{
        em.getTransaction().begin();
        em.persist(h);
        em.getTransaction().commit();
        }catch(PersistenceException pe){
            if(em.getTransaction().isActive()){
                em.getTransaction().rollback();
            }
        }
    }

    public void afegir(String referencia, String adreca, String poblacio, double superficie,
        int habitacions, int anyConstruccio){
        
        Habitatge h = new Habitatge(referencia,adreca,poblacio, superficie,habitacions,anyConstruccio);
        try{
        em.getTransaction().begin();
        em.persist(h);
        em.getTransaction().commit();
        }catch(PersistenceException pe){
            if(em.getTransaction().isActive()){
                em.getTransaction().rollback();
            }
        }
    }
    //metodo no modificable, añadir id a parte


    public Optional<Habitatge> consultar(Long id){
        return Optional.ofNullable(em.find(Habitatge.class, id));
    }//select por id- optional , que pugui ser null, si no troba res, retorna un optional buit


    public boolean esborrar(Long id){
        Habitatge h = em.find(Habitatge.class,id);
        
        if(h == null){
            return false;
        }
        try{
            em.getTransaction().begin();
            em.remove(h);
            em.getTransaction().commit();
        em.remove(h);
        }catch(PersistenceException pe){
            if(em.getTransaction().isActive()){
                em.getTransaction().rollback();
            }
        }
        return true;
    }

    public void actualitzar(Habitatge h){
        em.merge(h);
    }

    public boolean modificar(Long id, int habitacions, double superficie){
        Habitatge h = em.find(Habitatge.class,id);
        
        if(h == null){
            return false;
        }
        //operacion
        try {
            em.getTransaction().begin();
            h.setSuperficie(superficie);
            h.setHabitacions(habitacions);
            em.getTransaction().commit();
        } catch (PersistenceException pe) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
        }
        return true;
    }



    
}
