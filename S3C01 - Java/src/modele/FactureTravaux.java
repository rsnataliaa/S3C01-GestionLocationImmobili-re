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

    public FactureTravaux(String Num, float Montant, String NatureTravaux, float MontantNonDeductible,
                          float Reduction, String DatePaiement, Devis devis, Bien bien) {
        this.NumFacture = Num;
        this.MontantFacture = Montant;
        this.Entreprise = devis.getEntreprise();
        this.NatureTravaux = NatureTravaux;
        this.MontantNonDeductible = MontantNonDeductible;
        this.Reduction = Reduction;
        this.MontantADeclarer = null;
        this.DatePaiement = DatePaiement;
        this.Devis = devis;
        this.Bien = bien;
    }

    public String getNumFacture() {
        return this.NumFacture;
    }

    public void setNumFacture(String numFacture) {
        this.NumFacture = numFacture;
    }

    public float getMontantFacture() {
        return this.MontantFacture;
    }

    public void setMontantFacture(float montantFacture) {
        this.MontantFacture = montantFacture;
    }

    public String getEntreprise() {
        return this.Entreprise;
    }

    public void setEntreprise(String entreprise) {
        this.Entreprise = entreprise;
    }

    public String getNatureTravaux() {
        return this.NatureTravaux;
    }

    public void setNatureTravaux(String natureTravaux) {
        this.NatureTravaux = natureTravaux;
    }

    public float getMontantNonDeductible() {
        return this.MontantNonDeductible;
    }

    public void setMontantNonDeductible(float montantNonDeductible) {
        this.MontantNonDeductible = montantNonDeductible;
    }

    public float getReduction() {
        return this.Reduction;
    }

    public void setReduction(float reduction) {
        this.Reduction = reduction;
    }

    public Float getMontantADeclarer() {
        return this.MontantADeclarer;
    }

    public void setMontantADeclarer(Float montantADeclarer) {
        this.MontantADeclarer = montantADeclarer;
    }

    public String getDatePaiement() {
        return this.DatePaiement;
    }

    public void setDatePaiement(String datePaiement) {
        this.DatePaiement = datePaiement;
    }

    public Devis getDevis() {
        return this.Devis;
    }

    public void setDevis(Devis devis) {
        this.Devis = devis;
    }

    public Bien getBien() {
        return this.Bien;
    }

    public void setBien(Bien bien) {
        this.Bien = bien;
    }
}
