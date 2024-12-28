package modele;

import modele.dao.DaoAssurance;
import modele.dao.requetes.RequeteSelectAssuranceById;

public class Assurance {

    private String numContrat;
    private Float Prime;
    private Float quotiteJurisprudence;
    private Float montantQuotite;
    private Float total;
    private Float augmentationTotale;
    private String dateContrat;
    private ProtectionJuridique ProtectionJuridique;
    private Batiment Batiment;
    private String numAssurancePrec;
    private static final DaoAssurance daoAssurance = new DaoAssurance();

    public Assurance(String nContrat, Float prime, ProtectionJuridique PJ, Float quotiteJurisprudence,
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

    public Float getPrime() {
        return Prime;
    }

    public Float getQuotiteJurisprudence() {
        return quotiteJurisprudence;
    }

    public Float getMontantQuotite() {
        return montantQuotite;
    }

    public Float getTotal() {
        return total;
    }

    public Float getAugmentationTotal() {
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
        Assurance assurancePrec = null;
        try {
            assurancePrec = daoAssurance.findById(new RequeteSelectAssuranceById(), this.numAssurancePrec);
        }catch (Exception e) {
            e.printStackTrace();
        }
        return assurancePrec;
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