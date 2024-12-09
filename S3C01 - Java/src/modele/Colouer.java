package modele;

public class Colouer {

    private String IDContratColoc;
    private String IDLocataire;

    private String DateDebutOccupation;
    private String DateFinOccupation;
    private float QuotiteLoyer;
    private float QuotiteProvision;
    private String DernierLoyerPaye;
    private float PaiementAEffectuer;
    private boolean PaiementAJour_ON;

    public Colouer(Bail coloc, Locataire loc, String DateDebut, String DateFin, float Loyer,
                   float Provision, String DernierLoyerPaye, float PaiementAFaire, boolean AJour) {
        this.IDContratColoc = coloc.getIDContrat();
        this.IDLocataire = loc.getIDLocataire();
        this.DateDebutOccupation = DateDebut;
        this.DateFinOccupation = DateFin;
        this.QuotiteLoyer = Loyer;
        this.QuotiteProvision = Provision;
        this.DernierLoyerPaye = DernierLoyerPaye;
        this.PaiementAEffectuer = PaiementAFaire;
        this.PaiementAJour_ON = AJour;
    }

}
