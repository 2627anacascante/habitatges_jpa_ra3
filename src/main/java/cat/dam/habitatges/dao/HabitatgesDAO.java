package cat.dam.habitatges.dao;

import jakarta.persistence.EntityManager;
import cat.dam.habitatges.model.*;
import jakarta.persistence.PersistenceException;
import java.util.Optional;

public class HabitatgesDAO {

    private final EntityManager em;
    //Entity manager sera 1 parametro que se inyectara en la clase y permitira hacer el persist, el find, y los metodos q actuan sobre la entidad

    public HabitatgesDAO(EntityManager em) {
        this.em = em;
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

    public Optional<Habitatge> cercarPerId(Long id){
        return Optional.ofNullable(em.find(Habitatge.class, id));
    }//select por id- optional , que pugui ser null, si no troba res, retorna un optional buit

    public boolean esborrar(Long id){
        Habitatge h = em.find(Habitatge.class,id);
        
        if(h == null){
            return false;
        }
        em.remove(h);
        return true;
    }

    public void actualitzar(Habitatge h){
        em.merge(h);
    }

    
}
