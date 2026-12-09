/*Habitatge (taula habitatges)
id (Long): clau primària generada per la base de dades.
referenciaCadastral (String): columna referencia_cadastral. Obligatori, únic, 20 caràcters.
adreca (String): obligatori, 150 caràcters. Carrer, número, pis i porta.
poblacio (String): obligatori, 50 caràcters.
superficie (double): en m².
habitacions (int).
anyConstruccio (int): columna any_construccio. Obligatori.
antiguitat (int): @Transient, no es guarda a la base de dades. Anys des de la construcció.
certificat (CertificatEnergetic): columna id_certificat. Clau forana única, pot ser null. Relació un a un.
*/

import java.beans.Transient;
import jakarta.persistent.Entity;

@Entity//entidad persistente
@Table(name =Habitatge)
//crea taula a la bbdd q tindra aquests atributs
public class Habitatge {

    @Id//primary key, se genere automaticament
    @Column(name = "id")//nom columna
    long id;
    @Column(name = "referenciaCadastral")
    String referenciaCadastral;
    @Column(name = "adreca")
    String adreca;
    @Column(name = "poblacio")
    String poblacio;
    @Column(name = "superficie")
    double superficie;
    @Column(name = "habitacions")
    int habitacions;
    @Column(name = "anyConstruccio")
    int anyConstruccio;
    @Transient//no se guarde en bbdd
    @Column(name = "antiguitat")
    int antiguitat;
    @Column(name = "id_certificat")
    long id_certificat;
    //@OneToOne//1-1. JC- Clave Foranea unica, no null. 1 vivienda-1 certificat
    //@JoinColumn(name = "id_certificat", unique = true, nullable = true)
    //private CertificatEnergetic id_certificat;


    public Habitatge(){}

    public Habitatge(
        long id, String referenciaCadastral, String adreca, String poblacio, 
        double superficie, int habitacions, int anyConstruccio, int antiguitat, 
        long id_certificat)
    {
        this.id = id;
        this.referenciaCadastral = referenciaCadastral;
        this.adreca = adreca;
        this.poblacio = poblacio;
        this.superficie = superficie;
        this.habitacions = habitacions;
        this.anyConstruccio = anyConstruccio;
        this.antiguitat= antiguitat;
        this.id_certificat = id_certificat;

    }


}