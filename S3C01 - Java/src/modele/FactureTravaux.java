package modele;
public class FactureTravaux {

    private String NumFacture;
    private float MontantFacture;
    private String Entreprise;
    private String NatureTravaux;
    private float MontantNonDeductible;
    private float Reduction;
    private Float MontantADeclarer;
    private String DatePaiement;
    private Devis Devis;
    private Bien Bien;

    public FactureTravaux(String Num, float Montant, String Entreprise, String NatureTravaux, float MontantNonDeductible,
                          float Reduction, String DatePaiement, Devis devis, Bien bien) {
        this.NumFacture = Num;
        this.MontantFacture = Montant;
        this.Entreprise = Entreprise;
        this.NatureTravaux = NatureTravaux;
        this.MontantNonDeductible = MontantNonDeductible;
        this.Reduction = Reduction;
        this.MontantADeclarer = null;
        this.DatePaiement = DatePaiement;
        this.Devis = devis;
        this.Bien = bien;
    }

    public void setMontantADeclarer (float MontantADeclarer) {
        this.MontantADeclarer = MontantADeclarer;
    }
}
