package cat.dam.habitatges;

import java.time.LocalDate;

import cat.dam.habitatges.dao.HabitatgeDAO;
import cat.dam.habitatges.model.CertificatEnergetic;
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
  try {
            HabitatgeDAO hdao = new HabitatgeDAO(em);
            //creem l'objecte
            Habitatge h = new Habitatge("9872023VH5797S0001WX","Carrer de Mallorca, 245, 3r 2a",
                        "Barcelona", 85.5,3,1978,0,null);

            CertificatEnergetic certificat = new CertificatEnergetic(
                "CE-2024-894321",          // numeroRegistre (String)
                "B",                       // qualificacio (String - ej. A, B, C, D, E, F, G)
                42.5,                      // consum (double - kWh/m² año)
                8.9,                       // emissions (double - kg CO2/m² año)
                LocalDate.of(2024, 5, 15), // dataEmissio (LocalDate)
                LocalDate.of(2034, 5, 15)  // dataCaducitat (LocalDate - suelen durar 10 años)
            );
            //obrim el contexte de persistència
                h.setIdCertificat(certificat);
                hdao.inserir(h);
                //guardar la habitacion en local
            } catch (RuntimeException rex) {
                //preguntem si la transacció està activa per fer el rollback
                em.getTransaction().rollback();
            }

        }
    }
}
