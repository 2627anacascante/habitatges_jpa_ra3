package cat.dam.habitatges.controlador;

import java.util.Optional;

import cat.dam.habitatges.dao.CertificatsDAO;
import cat.dam.habitatges.dao.HabitatgesDAO;
import cat.dam.habitatges.model.CertificatEnergetic;
import cat.dam.habitatges.model.Habitatge;
import cat.dam.habitatges.view.CertificatView;

public class CertificatController {


    private CertificatView cView = new CertificatView();
    private CertificatsDAO cDao = new CertificatsDAO(null);
    private HabitatgesDAO hdao = new HabitatgesDAO(null);


    public Long conseguirID() {
        Long idCertificat = -1L;
        Long idHabitatge = cView.demanarIdHabitatge();

        Optional<Habitatge> resultat = hdao.consultar(idHabitatge);

        if (resultat.isPresent()) {
            CertificatEnergetic c = resultat.get().getIdCertificat();

            if (c != null) {
                idCertificat = c.getidC();
            }
        }
        return idCertificat;
    }



    //final es inmutable y no se puede inyectar como parametro
    public CertificatController(CertificatView cView, CertificatsDAO cDao){
        this.cView = cView;
        this.cDao = cDao;
    }

    public void registrar(){
        System.out.println("registrar");
        cDao.registrar(cView.demanarIdHabitatge(), cView.demanarNumeroRegistre(), cView.demanarQualificacio(),
         cView.demanarConsum(), cView.demanarEmissions(), cView.demanarDataEmissio(), cView.demanarDataCaducitat());
    }

    public void consultar() {
        System.out.println("consultar");
        cDao.consultar(this.conseguirID()).ifPresent(certificat ->
            System.out.println(certificat.toString())
        );
    }

    public void modificarQualificacio() {
        System.out.println("Modificar qualificacio");
        cDao.modificarQualificacio(cView.demanarIdHabitatge(), cView.demanarQualificacio());
    }

    public void esborrar() {
        System.out.println("esborrar");
        cDao.esborrar(this.conseguirID());
    }

}
