package modele;


public class Location extends Bail {

    private String DateFinBail;
    private String StatutBail;
    private String DateDernierLoyer;
    private float PaiementAEffectuer;
    private Boolean paiementAJour;
    private Locataire Locataire;

    public Location(String ID, float Loyer, float Caution, int IndiceInit, String DateSignBail, float ValeurProvInit,
                    String Statut, Bien bien, String dateFinBail, String statutActuelBail, String DateDernierLoyer,
                    float paiementAEffectuer, Locataire loc) {
        super(ID, Loyer, Caution, IndiceInit, DateSignBail, ValeurProvInit, Statut, bien);
        this.DateFinBail = dateFinBail;
        this.StatutBail = statutActuelBail;
        this.DateDernierLoyer = DateDernierLoyer;
        this.PaiementAEffectuer = paiementAEffectuer;
        this.paiementAJour = null;
        this.Locataire = loc;
    }
    public Location(Bail bail, String dateFinBail, String statutActuelBail, String DateDernierLoyer,
                    float paiementAEffectuer, Locataire loc) {
        super(bail.getIDContrat(), bail.getLoyerTTC(), bail.getCaution(), bail.getIndiceInitial(), bail.getDateSignatureBail(), bail.getValeurProvisionInitiale(), bail.getStatutBail(), bail.getBien());
        this.DateFinBail = dateFinBail;
        this.StatutBail = statutActuelBail;
        this.DateDernierLoyer = DateDernierLoyer;
        this.PaiementAEffectuer = paiementAEffectuer;
        this.paiementAJour = null;
        this.Locataire = loc;
    }

    public String getDateFinBail() {
        return this.DateFinBail;
    }

    public void setDateFinBail(final String dateFinBail) {
        this.DateFinBail = dateFinBail;
    }

    @Override
    public String getStatutBail() {
        return this.StatutBail;
    }

    public void setStatutBail(final String statutBail) {
        this.StatutBail = statutBail;
    }

    public String getDateDernierLoyer() {
        return this.DateDernierLoyer;
    }

    public void setDateDernierLoyer(final String dateDernierLoyer) {
        this.DateDernierLoyer = dateDernierLoyer;
    }

    public float getPaiementAEffectuer() {
        return this.PaiementAEffectuer;
    }

    public void setPaiementAEffectuer(final float paiementAEffectuer) {
        this.PaiementAEffectuer = paiementAEffectuer;
    }

    public Boolean getPaiementAJour() {
        return this.paiementAJour;
    }

    public void setPaiementAJour(final Boolean paiementAJour) {
        this.paiementAJour = paiementAJour;
    }

    public Locataire getLocataire() {
        return this.Locataire;
    }

    public void setLocataire(final Locataire locataire) {
        this.Locataire = locataire;
    }
}
