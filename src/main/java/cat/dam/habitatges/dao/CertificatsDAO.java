package cat.dam.habitatges.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.PersistenceException;
import cat.dam.habitatges.model.CertificatEnergetic;

import java.time.LocalDate;
import java.util.Optional;

public class CertificatsDAO {

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("habitatgesPU");
    private EntityManager em = emf.createEntityManager();

    public CertificatsDAO(EntityManager em) {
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


 public boolean registrar(Long idHabitatge, String numeroRegistre, String qualificacio, 
    double consum, double emissions, LocalDate dataEmissio, LocalDate dataCaducitat){

        CertificatEnergetic c = em.find(CertificatEnergetic.class, idHabitatge);
        if(c ==null){
            return false;
        }
        c =new CertificatEnergetic(numeroRegistre,
                qualificacio, consum, emissions, dataEmissio, dataCaducitat); 
            try{
            em.getTransaction().begin();
            em.persist(c);
            em.getTransaction().commit();
            }
            catch(PersistenceException pe){
                if(em.getTransaction().isActive()){
                    em.getTransaction().rollback();
                }
            }
        return true;
    }



public Optional<CertificatEnergetic> consultar(Long id){
    return Optional.ofNullable(em.find(CertificatEnergetic.class, id));
}

public boolean modificarQualificacio(Long idHabitatge, String qualificacio){
    CertificatEnergetic c = em.find(CertificatEnergetic.class, idHabitatge);
        if(c ==null){
            return false;
        }
        try{
            em.getTransaction().begin();
            c.setQualificacio(qualificacio);
            em.getTransaction().commit();
        }catch(PersistenceException pe){
                if(em.getTransaction().isActive()){
                    em.getTransaction().rollback();
                }
            }
        return true;
}

public boolean esborrar(Long id){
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
