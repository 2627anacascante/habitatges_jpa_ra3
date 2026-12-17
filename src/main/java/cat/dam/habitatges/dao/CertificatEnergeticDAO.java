package cat.dam.habitatges.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceException;
import cat.dam.habitatges.model.CertificatEnergetic;
import java.util.Optional;

public class CertificatEnergeticDAO {

    private final EntityManager em;

    public CertificatEnergeticDAO(EntityManager em) {
        this.em = em;
    }

    public void inserir(CertificatEnergetic c){
        try{em.getTransaction().begin();
        em.persist(c);
        em.getTransaction().commit();
    } catch (PersistenceException pe) {
        em.getTransaction().rollback();
        if (em.getTransaction().isActive()) {
            em.getTransaction().rollback();
        }
    }    
}

public Optional<CertificatEnergetic> cercarPerId(Long id){
    return Optional.ofNullable(em.find(CertificatEnergetic.class, id));
}

public boolean borrar(Long id){
    CertificatEnergetic c= em.find(CertificatEnergetic.class,id);
    if(c== null){
        return false;
    }
    em.remove(c);
    return true;
}
public void actualitzar(CertificatEnergetic c){
    em.merge(c);
}
}
