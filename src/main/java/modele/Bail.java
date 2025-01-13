package modele;

import java.util.Objects;

public class Bail {

    private String IDContrat;
    private float LoyerTTC;
    private float Caution;
    private int IndiceInitial;
    private String DateSignatureBail;
    private float ValeurProvisionInitiale;
    private boolean BailActifON;

    private Bien Bien;


    public Bail(String ID, float Loyer, float Caution, int IndiceInit, String DateSignBail, float ValeurProvInit,
                boolean Statut, Bien bien) {
        this.IDContrat = ID;
        this.LoyerTTC = Loyer;
        this.Caution = Caution;
        this.IndiceInitial = IndiceInit;
        this.DateSignatureBail = DateSignBail;
        this.ValeurProvisionInitiale = ValeurProvInit;
        this.BailActifON = Statut;
        this.Bien = bien;
    }

    public String getIDContrat() {
        return this.IDContrat;
    }

    public float getLoyerTTC() {
        return this.LoyerTTC;
    }

    public float getCaution() {
        return Caution;
    }

    public int getIndiceInitial() {
        return this.IndiceInitial;
    }

    public String getDateSignatureBail() {
        return this.DateSignatureBail;
    }

    public float getValeurProvisionInitiale() {
        return this.ValeurProvisionInitiale;
    }

    public boolean getStatutBail() {
        return this.BailActifON;
    }

    public Bien getBien() {
        return this.Bien;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Bail bail)) return false;
        return Float.compare(LoyerTTC, bail.LoyerTTC) == 0 && Float.compare(Caution, bail.Caution) == 0 && IndiceInitial == bail.IndiceInitial && Float.compare(ValeurProvisionInitiale, bail.ValeurProvisionInitiale) == 0 && Objects.equals(IDContrat, bail.IDContrat) && Objects.equals(DateSignatureBail, bail.DateSignatureBail) && Objects.equals(BailActifON, bail.BailActifON) && this.getBien().equals(bail.getBien());
    }

    @Override
    public int hashCode() {
        return Objects.hash(IDContrat, LoyerTTC, Caution, IndiceInitial, DateSignatureBail, ValeurProvisionInitiale, BailActifON, Bien);
    }
}
