package modele;

import java.util.ArrayList;
import java.util.List;

public class Colouer {

    private String IDContratColoc;
    private List<Locataire> IDLocataires;

    private String DateDebutOccupation;
    private String DateFinOccupation;
    private float QuotiteLoyer;
    private float QuotiteProvision;
    private String DernierLoyerPaye;
    private float PaiementAEffectuer;
    private boolean PaiementAJour_ON;

    public Colouer(Bail coloc, String DateDebut, String DateFin, float Loyer,
                   float Provision, String DernierLoyerPaye, float PaiementAFaire, boolean AJour) {
        this.IDContratColoc = coloc.getIDContrat();
        this.IDLocataires = new ArrayList<Locataire>();
        this.DateDebutOccupation = DateDebut;
        this.DateFinOccupation = DateFin;
        this.QuotiteLoyer = Loyer;
        this.QuotiteProvision = Provision;
        this.DernierLoyerPaye = DernierLoyerPaye;
        this.PaiementAEffectuer = PaiementAFaire;
        this.PaiementAJour_ON = AJour;
    }

    public void addLocataire(Locataire loc) {
        this.IDLocataires.add(loc);
    }

    public void addLocataires(List<Locataire> locs) {
        this.IDLocataires.addAll(locs);
    }

}
