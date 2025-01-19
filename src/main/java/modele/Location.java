package modele;


import java.util.Objects;

public class Location extends Bail {

    private String DateFinBail;
    private String DateDernierLoyer;
    private Float PaiementAEffectuer;
    private Boolean paiementAJour;
    private Locataire Locataire;

    public Location(String ID, Float Loyer, Float Caution, int IndiceInit, String DateSignBail, Float ValeurProvInit,
                    String Statut, Bien bien, Boolean BailActif, String dateFinBail, String DateDernierLoyer,
                    Float paiementAEffectuer, Locataire loc) {
        super(ID, Loyer, Caution, IndiceInit, DateSignBail, ValeurProvInit, bien);
        super.setBailActifON(BailActif);
        this.DateFinBail = dateFinBail;
        this.DateDernierLoyer = DateDernierLoyer;
        this.PaiementAEffectuer = paiementAEffectuer;
        this.paiementAJour = false;
        this.Locataire = loc;
    }
    public Location(Bail bail, String dateFinBail, String DateDernierLoyer,
                    Float paiementAEffectuer, Locataire loc) {
        super(bail.getIDContrat(), bail.getLoyerTTC(), bail.getCaution(), bail.getIndiceInitial(), bail.getDateSignatureBail(), bail.getValeurProvisionInitiale(), bail.getBien());
        super.setBailActifON(bail.getBailActifON());
        this.DateFinBail = dateFinBail;
        this.DateDernierLoyer = DateDernierLoyer;
        this.PaiementAEffectuer = paiementAEffectuer;
        this.paiementAJour = false;
        this.Locataire = loc;
    }

    public String getDateFinBail() {
        return this.DateFinBail;
    }

    public void setDateFinBail(final String dateFinBail) {
        this.DateFinBail = dateFinBail;
    }

    public String getDateDernierLoyer() {
        return this.DateDernierLoyer;
    }

    public void setDateDernierLoyer(final String dateDernierLoyer) {
        this.DateDernierLoyer = dateDernierLoyer;
    }

    public Float getPaiementAEffectuer() {
        return this.PaiementAEffectuer;
    }

    public void setPaiementAEffectuer(final Float paiementAEffectuer) {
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

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Location location = (Location) o;
        return Objects.equals(DateFinBail, location.DateFinBail) && Objects.equals(DateDernierLoyer, location.DateDernierLoyer) && Objects.equals(PaiementAEffectuer, location.PaiementAEffectuer) && Objects.equals(paiementAJour, location.paiementAJour) && Objects.equals(Locataire, location.Locataire);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), DateFinBail, DateDernierLoyer, PaiementAEffectuer, paiementAJour, Locataire);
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
