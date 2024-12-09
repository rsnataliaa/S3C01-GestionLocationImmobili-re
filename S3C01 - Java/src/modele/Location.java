package modele;


public class Location extends Bail {

    private String DateFinBail;
    private String StatutBail;
    private String DateDernierLoyer;
    private float PaiementAEffectuer;
    private Boolean paiementAJour;
    private String IDLocataire;

    public Location(String ID, float Loyer, float Caution, int IndiceInit, String DateSignBail, float ValeurProvInit,
                    String Statut, Bien bien, String dateFinBail, String statutActuelBail, String DateDernierLoyer,
                    float paiementAEffectuer, Boolean paiementAJour, Locataire loc) {
        super(ID, Loyer, Caution, IndiceInit, DateSignBail, ValeurProvInit, Statut, bien);
        this.DateFinBail = dateFinBail;
        this.StatutBail = statutActuelBail;
        this.DateDernierLoyer = DateDernierLoyer;
        this.PaiementAEffectuer = paiementAEffectuer;
        this.paiementAJour = paiementAJour;
        this.IDLocataire = loc.getIDLocataire();
    }
}
