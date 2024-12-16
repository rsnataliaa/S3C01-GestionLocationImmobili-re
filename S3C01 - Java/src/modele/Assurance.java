package modele;

public class Assurance {

    private String numContrat;
    private float Prime;
    private float quotiteJurisprudence;
    private float montantQuotite;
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
        this.montantQuotite = PJ.getValeurPJ() * quotiteJurisprudence;
        this.total = null;
        this.augmentationTotale = null;
        this.dateContrat = Date;

        this.AssurancePrec = nContratPrec;
        this.Batiment = BatimentAssocie;
        this.ProtectionJuridique = PJ;
    }

    public void setTotal(float total) {
        this.total = total;
    }

    public void setAugmentationTotale(float augmentationTotale) {
        this.augmentationTotale = augmentationTotale;
    }
}