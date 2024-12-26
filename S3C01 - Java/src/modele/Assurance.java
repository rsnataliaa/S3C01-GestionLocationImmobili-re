package modele;

import modele.dao.DaoAssurance;
import modele.dao.requetes.RequeteSelectAssuranceById;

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
    private String numAssurancePrec;


    public Assurance(String nContrat, float prime, ProtectionJuridique PJ, float quotiteJurisprudence,
                     String Date, Batiment BatimentAssocie, String nContratPrec) {
        this.numContrat = nContrat;
        this.Prime = prime;
        this.quotiteJurisprudence = quotiteJurisprudence;
        this.montantQuotite = null;
        this.total = null;
        this.augmentationTotale = null;
        this.dateContrat = Date;
        this.numAssurancePrec = nContratPrec;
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

    public String getNumAssurancePrec() {
        return numAssurancePrec;
    }
    public Assurance getAssurancePrec() {
        try {
            return new DaoAssurance().findById(new RequeteSelectAssuranceById(), this.numAssurancePrec);
        }catch (Exception e) {
            e.printStackTrace();
        }
        return null;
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