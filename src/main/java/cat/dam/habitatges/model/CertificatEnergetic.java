/*CertificatEnergetic (taula certificats)
id (Long): clau primària generada per la base de dades.
numeroRegistre (String): columna numero_registre. Obligatori, únic.
qualificacio (String): obligatori, 1 caràcter. Una lletra de la A a la G.
consum (double): en kWh/m² any.
emissions (double): en kg CO₂/m² any.
dataEmissio (LocalDate): columna data_emissio. Obligatori.
dataCaducitat (LocalDate): columna data_caducitat. Obligatori.*/
package cat.dam.habitatges.model;

import java.time.LocalDate;
import java.time.Year;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.FetchType;
import jakarta.persistence.Transient;

@Entity
@Table(name = "CertificatEnergetic")

public class CertificatEnergetic {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)//PK
    @Column(name = "idC")
    private Long idC;
    @Column(name = "numeroRegistre", unique= true, nullable= false)
    private String numeroRegistre;
    @Column(name = "qualificacio", nullable = false)
    private String qualificacio;
    @Column(name = "consum")
    private double consum;
    @Column(name="emissions")
    private double emissions;
    @Column(name="dataEmissio", nullable = false)
    private LocalDate dataEmissio;
    @Column(name= "dataCaducitat", nullable = false)
    private LocalDate dataCaducitat;
    @OneToOne(mappedBy= "idCertificat", fetch = FetchType.LAZY)
    private Habitatge habitatge;
    //mappedBy lleva el nombre exacto del atributo de la entidad propietaria que contiene la clave foránea
    //no lleva cascade, ni orphanRemoval, ni JoinColumn, porque no es la entidad propietaria de la relación

    public CertificatEnergetic(){}

    public CertificatEnergetic(
        String numeroRegistre, String qualificacio, double consum, double emissions,
        LocalDate dataEmissio, LocalDate dataCaducitat
    ){
        this.numeroRegistre= numeroRegistre;
        this.qualificacio = qualificacio;
        this.consum= consum;
        this.emissions = emissions;
        this.dataEmissio = dataEmissio;
        this.dataCaducitat = dataCaducitat;
    }

    public Long getidC(){
        return idC;
    }

    public String getNumeroRegistre(){
        return numeroRegistre;
    }

    public void setNumeroRegistre(String numeroRegistre){
        this.numeroRegistre= numeroRegistre;
    }

    public String getQualificacio(){
        return qualificacio;
    }

    public void setQualificacio(String qualificacio){
        this.qualificacio= qualificacio;
    }

    public double getConsum(){
        return consum;
    }

    public void setConsum(double consum){
        this.consum= consum;
    }

    public double getEmissions(){
        return emissions;
    }

    public void setEmissions(double emissions){
        this.emissions = emissions;
    }

    public LocalDate getDataEmissio(){
        return dataEmissio;
    }

    public void setDataEmissio( LocalDate dataEmissio){
        this.dataEmissio= dataEmissio;
    }

    public LocalDate getDataCaducitat(){
        return dataCaducitat;
    }

    public void setDataCaducitat(LocalDate dataCaducitat){
        this.dataCaducitat= dataCaducitat;
    }




    @Override
    public String toString(){
        return "CertificatEnergetic{ " +
        "idC=" + idC +
        ", numeroRegistre=" + numeroRegistre +
        ", qualificacio=" + qualificacio +
        ", consum=" + consum +
        ", emissions=" + emissions +
        ", dataEmissio=" + dataEmissio +
        ", dataCaducitat=" +dataCaducitat +
        "}";



    }
    
}