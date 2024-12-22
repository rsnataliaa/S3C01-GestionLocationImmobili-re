package modele;

public class Bail {

    private String IDContrat;
    private float LoyerTTC;
    private float Caution;
    private int IndiceInitial;
    private String DateSignatureBail;
    private float ValeurProvisionInitiale;
    private String StatutBail;

    private Bien Bien;


    public Bail(String ID, float Loyer, float Caution, int IndiceInit, String DateSignBail, float ValeurProvInit,
                String Statut, Bien bien) {
        this.IDContrat = ID;
        this.LoyerTTC = Loyer;
        this.Caution = Caution;
        this.IndiceInitial = IndiceInit;
        this.DateSignatureBail = DateSignBail;
        this.ValeurProvisionInitiale = ValeurProvInit;
        this.StatutBail = Statut;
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

    public String getStatutBail() {
        return this.StatutBail;
    }

    public Bien getBien() {
        return this.Bien;
    }
}
