package modele;

public class CompteurEauBatiment {

    private String NumCompteur;
    private int IndiceCompteur;
    private String FactureEau;
    private float PartieFixe;
    private float PartieVariable;
    private String DateChargeEau;

    public CompteurEauBatiment(String Num, int indice, String Facture, float fixe, float variable, String Date) {
        this.NumCompteur = Num;
        this.IndiceCompteur = indice;
        this.FactureEau = Facture;
        this.PartieFixe = fixe;
        this.PartieVariable = variable;
        this.DateChargeEau = Date;
    }

}
