package cat.dam.habitatges.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.PersistenceException;
import cat.dam.habitatges.model.CertificatEnergetic;
import cat.dam.habitatges.model.Habitatge;

import java.time.LocalDate;
import java.util.Optional;

public class CertificatsDAO {

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("habitatgesPU");
    private EntityManager em = emf.createEntityManager();

    public CertificatsDAO(EntityManagerFactory emf) {
        this.emf = emf;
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

        Habitatge habitatge = em.find(Habitatge.class, idHabitatge);

        if(habitatge == null || habitatge.getIdCertificat() != null){
            return false;
        }

        
        CertificatEnergetic c =new CertificatEnergetic(numeroRegistre,
                qualificacio, consum, emissions, dataEmissio, dataCaducitat); 
            try{
            em.getTransaction().begin();
            em.persist(c);//grabas objeto
            habitatge.setIdCertificat(c);//le añades al id casa, el id certificado
            em.getTransaction().commit();
            }
            catch(PersistenceException pe){
                if(em.getTransaction().isActive()){
                    em.getTransaction().rollback();
                }
            }
            return true;
    }
        

//ya unes las tablas con el id habitatge


public Optional<CertificatEnergetic> consultar(Long id){
    return Optional.ofNullable(em.find(CertificatEnergetic.class, id));
}



public boolean modificarQualificacio(Long idHabitatge, String qualificacio){
    Habitatge habitatge = em.find(Habitatge.class, idHabitatge);
    if (habitatge == null || habitatge.getIdCertificat() == null) {
        return false;
    }

    CertificatEnergetic c = habitatge.getIdCertificat();//obtienes el certificado de la casa
    try {
        em.getTransaction().begin();
        c.setQualificacio(qualificacio);
        em.getTransaction().commit();
        return true;
    } catch (PersistenceException pe) {
        if (em.getTransaction().isActive()) {
            em.getTransaction().rollback();
        }
        return false;
    }
}

public boolean esborrar(Long id){
    Habitatge habitatge = em.find(Habitatge.class, id);

    CertificatEnergetic c= em.find(CertificatEnergetic.class,id);
    if(habitatge == null || c== null){
        return false;
    }
    try{
    em.getTransaction().begin();
    habitatge.setIdCertificat(null);//desvinculas el certificado de la casa
    em.remove(c);
    em.getTransaction().commit();
    }catch(PersistenceException pe){
        if(em.getTransaction().isActive()){
            em.getTransaction().rollback();
        }
    }
    return true;
}
public void actualitzar(CertificatEnergetic c){
    em.merge(c);
}
}
