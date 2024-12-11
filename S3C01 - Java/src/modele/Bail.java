package modele;


public class Bail {

    private String IDContrat;
    private float LoyerTTC;
    private float Caution;
    private int IndiceInitial;
    private String DateSignatureBail;
    private float ValeurProvisionInitiale;
    private String StatutBail;

    private String IDBien;


    public Bail(String ID, float Loyer, float Caution, int IndiceInit, String DateSignBail, float ValeurProvInit,
                String Statut, Bien bien) {
        this.IDContrat = ID;
        this.LoyerTTC = Loyer;
        this.Caution = Caution;
        this.IndiceInitial = IndiceInit;
        this.DateSignatureBail = DateSignBail;
        this.ValeurProvisionInitiale = ValeurProvInit;
        this.StatutBail = Statut;
        this.IDBien = bien.getIDBien();
    }

    public String getIDContrat() {
        return this.IDContrat;
    }
}
