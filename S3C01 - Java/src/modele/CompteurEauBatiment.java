package modele;

public class CompteurEauBatiment {

    private String NumCompteur;
    private int IndiceCompteur;
    private String FactureEau;
    private float PartieFixe;
    private Float PartieVariable;
    private String DateChargeEau;
    private CompteurEauBatiment CompteurEauPrec;

    public CompteurEauBatiment(String Num, int indice, String Facture, float fixe, String Date, CompteurEauBatiment compteurEauPrec) {
        this.NumCompteur = Num;
        this.IndiceCompteur = indice;
        this.FactureEau = Facture;
        this.PartieFixe = fixe;
        this.PartieVariable = null;
        this.DateChargeEau = Date;
        this.CompteurEauPrec = compteurEauPrec;
    }

    public void setPartieVariable(Float PartieVariable) {
        this.PartieVariable = PartieVariable;
    }

}
