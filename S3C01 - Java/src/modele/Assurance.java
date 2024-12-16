package modele;


public class Assurance {

    private String numContrat;
    private float Prime;
    private float quotiteJurisprudence;
    private float montantQuotite;
    private Float total;
    private Float augmentationTotale;
    private String dateContrat;

    private String IDProtectionJuridique;
    private String IDBatiment;
    private String IDAssurancePrec;


    public Assurance(String nContrat, float prime, ProtectionJuridique PJ, float quotiteJurisprudence,
                     String Date, Batiment BatimentAssocie, String nContratPrec) {
        this.numContrat = nContrat;
        this.Prime = prime;
        this.quotiteJurisprudence = quotiteJurisprudence;
        this.montantQuotite = PJ.getValeurPJ() * quotiteJurisprudence;
        this.total = null;
        this.augmentationTotale = null;
        this.dateContrat = Date;

        this.IDAssurancePrec = nContratPrec;
        this.IDBatiment = BatimentAssocie.getIDBatiment();
        this.IDProtectionJuridique = PJ.getIDProtectionJuridique();
    }

    public void setTotal(float total) {
        this.total = total;
    }

    public void setAugmentationTotale(float augmentationTotale) {
        this.augmentationTotale = augmentationTotale;
    }
}