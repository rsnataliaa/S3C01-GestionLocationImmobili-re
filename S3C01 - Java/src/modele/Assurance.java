package modele;

public class Assurance {

    private String numContrat;
    private float Prime;
    private float quotiteJurisprudence;
    private Float montantQuotite;
    private Float total;
    private Float augmentationTotale;
    private String dateContrat;

    private ProtectionJuridique ProtectionJuridique;
    private Batiment Batiment;
    private Assurance AssurancePrec;


    public Assurance(String nContrat, float prime, ProtectionJuridique PJ, float quotiteJurisprudence,
                     String Date, Batiment BatimentAssocie, Assurance nContratPrec) {
        this.numContrat = nContrat;
        this.Prime = prime;
        this.quotiteJurisprudence = quotiteJurisprudence;
        this.montantQuotite = null;
        this.total = null;
        this.augmentationTotale = null;
        this.dateContrat = Date;

        this.AssurancePrec = nContratPrec;
        this.Batiment = BatimentAssocie;
        this.ProtectionJuridique = PJ;
    }

    public String getNumContrat() {
        return numContrat;
    }

    public float getPrime() {
        return Prime;
    }

    public float getQuotiteJurisprudence() {
        return quotiteJurisprudence;
    }

    public float getMontantQuotite() {
        return montantQuotite;
    }

    public float getTotal() {
        return total;
    }

    public float getAugmentationTotal() {
        return augmentationTotale;
    }

    public String getDateContrat() {
        return dateContrat;
    }

    public ProtectionJuridique getProtectionJuridique() {
        return ProtectionJuridique;
    }

    public Batiment getBatiment() {
        return Batiment;
    }

    public Assurance getAssurancePrec() {
        return AssurancePrec;
    }

    public void setMontantQuotite(Float montantQuotite) {
        this.montantQuotite = montantQuotite;
    }

    public void setTotal(Float total) {
        this.total = total;
    }

    public void setAugmentationTotale(Float augmentationTotale) {
        this.augmentationTotale = augmentationTotale;
    }
}