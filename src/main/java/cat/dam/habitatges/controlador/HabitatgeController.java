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
    //private Long idHabitatge = hView.demanarId();

    public HabitatgeController(HabitatgeView hView, HabitatgesDAO hdao) {
        this.hView = hView;
        this.hdao = hdao;
    }


    public void afegir() {
        System.out.println("afegir");
        hdao.afegir(hView.demanarReferenciaCadastral(), hView.demanarAdreca(), hView.demanarPoblacio(), 
        hView.demanarSuperficie(), hView.demanarHabitacions(), hView.demanarAnyConstruccio() );
    }

    public void consultar() {
        System.out.println("consultar");
        hdao.consultar(hView.demanarId()).ifPresent(habitatge -> 
            System.out.println(habitatge.toString())
        );

    }

    public void modificar() {
        System.out.println("modificar");
        hdao.modificar(hView.demanarId(), hView.demanarHabitacions(), hView.demanarSuperficie());
    }
    public void esborrar() {
        System.out.println("esborrar");
        hdao.esborrar(hView.demanarId());
    }
}

