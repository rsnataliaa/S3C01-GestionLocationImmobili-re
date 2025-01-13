package modele;


import java.util.Objects;

public class Location extends Bail {

    private String DateFinBail;
    private String DateDernierLoyer;
    private float PaiementAEffectuer;
    private Boolean paiementAJour;
    private Locataire Locataire;

    public Location(Bail bail, String dateFinBail, String DateDernierLoyer,
                    float paiementAEffectuer, Locataire loc) {
        super(bail.getIDContrat(), bail.getLoyerTTC(), bail.getCaution(), bail.getIndiceInitial(), bail.getDateSignatureBail(), bail.getValeurProvisionInitiale(), bail.getStatutBail(), bail.getBien());
        this.DateFinBail = dateFinBail;
        this.DateDernierLoyer = DateDernierLoyer;
        this.PaiementAEffectuer = paiementAEffectuer;
        this.paiementAJour = null;
        this.Locataire = loc;
    }

    public String getDateFinBail() {
        return this.DateFinBail;
    }

    public void setDateFinBail(String dateFinBail) {
        this.DateFinBail = dateFinBail;
    }

    public String getDateDernierLoyer() {
        return this.DateDernierLoyer;
    }

    public void setDateDernierLoyer(String dateDernierLoyer) {
        this.DateDernierLoyer = dateDernierLoyer;
    }

    public float getPaiementAEffectuer() {
        return this.PaiementAEffectuer;
    }

    public void setPaiementAEffectuer(float paiementAEffectuer) {
        this.PaiementAEffectuer = paiementAEffectuer;
    }

    public Boolean getPaiementAJour() {
        return this.paiementAJour;
    }

    public void setPaiementAJour(Boolean paiementAJour) {
        this.paiementAJour = paiementAJour;
    }

    public Locataire getLocataire() {
        return this.Locataire;
    }

    public void setLocataire(Locataire locataire) {
        this.Locataire = locataire;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Location location)) return false;
        return Float.compare(PaiementAEffectuer, location.PaiementAEffectuer) == 0 && Objects.equals(DateFinBail, location.DateFinBail) && Objects.equals(DateDernierLoyer, location.DateDernierLoyer) && Locataire.equals(location.Locataire);
    }

    @Override
    public int hashCode() {
        return Objects.hash(DateFinBail, DateDernierLoyer, PaiementAEffectuer, paiementAJour, Locataire);
    }

    @Override
    public String toString() {
        return "Location{" +
                "DateFinBail='" + DateFinBail + '\'' +
                ", DateDernierLoyer='" + DateDernierLoyer + '\'' +
                ", PaiementAEffectuer=" + PaiementAEffectuer +
                ", paiementAJour=" + paiementAJour +
                ", Locataire=" + Locataire +
                '}';
    }
}
