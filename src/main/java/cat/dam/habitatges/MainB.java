package cat.dam.habitatges;

import java.time.LocalDate;
import java.util.Optional;

import cat.dam.habitatges.dao.HabitatgesDAO;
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


public class MainB {
    public static void main(String[] args) {
        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory("habitatgesPU");
             EntityManager em = emf.createEntityManager()) {
                //el entity manager es el que gestiona la persistencia de datos, es el que hace las transacciones
                //crear una transacción para poder hacer operaciones de persistencia
                 HabitatgesDAO hdao = new HabitatgesDAO(em);
//habitatgeDao va fuera del try porque no es necesario cerrarlo, ya que no tiene recursos que liberar, solo necesita el entity manager para hacer las operaciones de persistencia
                 Long id = null;
  try {
           
            //creem l'objecte
            Habitatge h = new Habitatge("9872023VH5797S0001WX","Carrer de Mallorca, 245, 3r 2a",
                        "Barcelona", 85.5,3,1978);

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
                //el setIdCertificat hace que el id viaje a la tabla de certificado energetico, y se guarde en la tabla de habitatge
                //porque sino, el id del certificado no se guardaría en la tabla de habitatge, y no habría relación entre las dos tablas
                hdao.inserir(h);

                //em.getTransaction().commit();
                //el metodo inserir ya hace el commit, no hace falta hacerlo aquí
                
                id = h.getId();//guardem l'id per poder fer la cerca després
                //guardar la habitacion en local
            } catch (RuntimeException rex) {
                //preguntem si la transacció està activa per fer el rollback
                em.getTransaction().rollback();
            }
            //CERQUEM PER ID
            Optional<Habitatge> optH = hdao.cercarPerId(id);
            
            if (optH.isPresent()) {// si el optional no es null, es decir, si existeix l'habitatge amb aquest id
                Habitatge h = optH.get();// obtenim l'habitatge de l'optional
                System.out.println("Referencia cadastral: " + h.getReferenciaCadastral());
            } else {
                System.out.println("No existeix");
            }

            //hdao.actualitzar(optH.get());//actualitzem l'habitatge del optional amb el mateix id, pero amb les dades modificades
            if (optH.isPresent()) {
                try {
                    Habitatge h = optH.get();

                    em.getTransaction().begin();
                    h.setAdreca("Carrer 2, 123");
                    h.setPoblacio("Poble 2");
                    h.setSuperficie(40);
                    h.setHabitacions(1);
                    h.setAnyConstruccio(1991);
                    em.getTransaction().commit();
                } catch (RuntimeException rex) {
                    if (em.getTransaction().isActive()) {
                        em.getTransaction().rollback();
                    }
                    throw rex;
                    // relanzamos la excepción para que se pueda manejar en otro lugar si es necesario
                }
            }
            //hdao.esborrar(id);//esborrem l'habitatge amb aquest id
        }
    }
}

//JPQL busquedas + amplias
