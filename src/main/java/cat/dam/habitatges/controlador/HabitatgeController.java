package cat.dam.habitatges.controlador;

import cat.dam.habitatges.model.Habitatge;
import cat.dam.habitatges.model.CertificatEnergetic;
import cat.dam.habitatges.dao.CertificatsDAO;
import cat.dam.habitatges.dao.HabitatgesDAO;
import cat.dam.habitatges.view.CertificatView;
import cat.dam.habitatges.view.HabitatgeView;

public class HabitatgeController {

    private HabitatgeView hView = new HabitatgeView();
    private HabitatgesDAO hdao = new HabitatgesDAO(null);
    private Long idHabitatge = hView.demanarId();
    private CertificatsDAO cdao = new CertificatsDAO(null);

    public HabitatgeController(HabitatgeView hView, HabitatgesDAO hdao) {
        this.hView = hView;
        this.hdao = hdao;
    }

    public CertificatEnergetic conseguirIDC(){
        CertificatEnergetic idCertificat = hdao.consultar(idHabitatge)
        .map(Habitatge::getIdCertificat)
        .orElse(null);
        return idCertificat;
    }
    public void afegir() {
        System.out.println("afegir");
        hdao.afegir(hView.demanarReferenciaCadastral(), hView.demanarAdreca(), hView.demanarPoblacio(), 
        hView.demanarSuperficie(), hView.demanarHabitacions(), hView.demanarAnyConstruccio() );
        hdao.afegirIdCertificat(idHabitatge, this.conseguirIDC());
    }

    public void consultar() {
        System.out.println("consultar");
        hdao.consultar(idHabitatge);
    }

    public void modificar() {
        System.out.println("modificar");
        hdao.modificar(idHabitatge, hView.demanarHabitacions(), hView.demanarSuperficie());
    }
    public void esborrar() {
        System.out.println("esborrar");
        hdao.esborrar(idHabitatge);
    }
}

