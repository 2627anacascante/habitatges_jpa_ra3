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
package cat.dam.habitatges.model;

import java.time.Year;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

@Entity//entidad persistente
@Table(name ="Habitatge")
//crea taula a la bbdd q tindra aquests atributs
public class Habitatge {

    @Id//primary key, se genere automaticament
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")//nom columna
    private Long id;
    @Column(name = "referenciaCadastral")
    private String referenciaCadastral;
    @Column(name = "adreca")
    private String adreca;
    @Column(name = "poblacio")
    private String poblacio;
    @Column(name = "superficie")
    private double superficie;
    @Column(name = "habitacions")
    private int habitacions;
    @Column(name = "anyConstruccio")
    private int anyConstruccio;

    @Transient//no se guarde en bbdd
    @Column(name = "antiguitat")
    private int antiguitat;

    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    //1-1. JC- Clave Foranea unica, no null. 1 vivienda-1 certificat
    //FetchType.LAZY: no carrega el certificat fins que no es crida explícitament, 
    // solo se carga cuando se necesite, para optimizar el rendimiento y reducir la carga de datos innecesarios
    //Eager: carrega el certificat juntament amb l'habitatge, encara que no es faci servir
    //CascadeType.ALL: si s'elimina l'habitatge, s'elimina el certificat associat
    //les restriccions de clau forana las gestiona el cascade 
    //orphanRemoval = true es quan s'elimina l'entitat filla (certificat) quan s'elimina l'entitat pare (habitatge)
    @JoinColumn(name = "idCertificat", unique = true)
    private CertificatEnergetic idCertificat;
    //Join Column solo aparece en 1 de las 2 entidades
    //en la q es propietaria: habitatge es propietaria de certificat
    //inyecta certificado, inyectas 1 clase dentro de otra
    //en la entidad receptora, se pone @OneToOne(mappedBy = "Certificat")
    //No hace falta columnname ya que seria duplicado, ya que el nombre de la columna es el mismo que el nombre del atributo de la clase


    public Habitatge(){}

    public Habitatge(
        String referenciaCadastral, String adreca, String poblacio,
        double superficie, int habitacions, int anyConstruccio) 
        // int antiguitat- no porque es transient, no se guarda en la bbdd
        // CertificatEnergetic idCertificat, no porque es una FK, no va en el constructor, se asigna con el setter)
    {
        this.referenciaCadastral = referenciaCadastral;
        this.adreca = adreca;
        this.poblacio = poblacio;
        this.superficie = superficie;
        this.habitacions = habitacions;
        this.anyConstruccio = anyConstruccio;
        // this.antiguitat= antiguitat;
        // this.idCertificat = idCertificat;

    }
    //Pojo- plain old java objects- atributs, constructors, getters, i setters, sense metodes d'accio


    public Long getId() {
        return id;
    }


    public String getReferenciaCadastral() {
        return referenciaCadastral;
    }


    public void setReferenciaCadastral(String referenciaCadastral) {
        this.referenciaCadastral = referenciaCadastral;
    }


    public String getAdreca() {
        return adreca;
    }


    public void setAdreca(String adreca) {
        this.adreca = adreca;
    }


    public String getPoblacio() {
        return poblacio;
    }


    public void setPoblacio(String poblacio) {
        this.poblacio = poblacio;
    }


    public double getSuperficie() {
        return superficie;
    }


    public void setSuperficie(double superficie) {
        this.superficie = superficie;
    }


    public int getHabitacions() {
        return habitacions;
    }


    public void setHabitacions(int habitacions) {
        this.habitacions = habitacions;
    }


    public int getAnyConstruccio() {
        return anyConstruccio;
    }


    public void setAnyConstruccio(int anyConstruccio) {
        this.anyConstruccio = anyConstruccio;
    }


    // Es calcula cada vegada a partir de l'any de construcció; no es guarda a la BD
    public int getAntiguitat() {
        antiguitat = Year.now().getValue() - anyConstruccio;
        return antiguitat;
    }


    public CertificatEnergetic getIdCertificat() {
        return idCertificat;
    }


    public void setIdCertificat(CertificatEnergetic idCertificat) {
        this.idCertificat = idCertificat;
    }


    @Override
    public String toString() {
        return "Habitatge{" +
                "id= " + id +
                ", referenciaCadastral= '" + referenciaCadastral + '\'' +
                ", adreca= '" + adreca + '\'' +
                ", poblacio= '" + poblacio + '\'' +
                ", superficie= " + superficie +
                ", habitacions= " + habitacions +
                ", anyConstruccio= " + anyConstruccio +
                ", antiguitat= " + getAntiguitat() +
                ", idCertificat= " + idCertificat +
                "}";
    }
}

//