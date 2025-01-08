package modele;

import modele.dao.DaoAssurance;
import modele.dao.requetes.RequeteSelectAssuranceById;

public class Assurance {

    private final String numContrat;
    private final float Prime;
    private final float quotiteJurisprudence;
    private Float montantQuotite;
    private Float total;
    private Float augmentationTotale;
    private final String dateContrat;
    private final ProtectionJuridique ProtectionJuridique;
    private final Batiment Batiment;
    private final String numAssurancePrec;

    private static final DaoAssurance daoAssurance = new DaoAssurance();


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
        return this.numContrat;
    }

    public float getPrime() {
        return this.Prime;
    }

    public float getQuotiteJurisprudence() {
        return this.quotiteJurisprudence;
    }

    public Float getMontantQuotite() {
        return this.montantQuotite;
    }

    public Float getTotal() {
        return this.total;
    }

    public Float getAugmentationTotal() {
        return this.augmentationTotale;
    }

    public String getDateContrat() {
        return this.dateContrat;
    }

    public ProtectionJuridique getProtectionJuridique() {
        return this.ProtectionJuridique;
    }

    public Batiment getBatiment() {
        return this.Batiment;
    }

    public String getNumAssurancePrec() {
        return this.numAssurancePrec;
    }

    public Assurance getAssurancePrec() {
        Assurance assurancePrec = null;
        try {
            assurancePrec = daoAssurance.findById(new RequeteSelectAssuranceById(), this.getNumAssurancePrec());
            return assurancePrec;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return assurancePrec;
    }

    public void setMontantQuotite(float montantQuotite) {
        this.montantQuotite = montantQuotite;
    }

    public void setTotal(Float total) {
        this.total = total;
    }

    public void setAugmentationTotale(Float augmentationTotale) {
        this.augmentationTotale = augmentationTotale;
    }

    @Override
    public String toString() {
        return "Assurance{" +
                "numContrat='" + numContrat + '\'' +
                ", Prime=" + Prime +
                ", quotiteJurisprudence=" + quotiteJurisprudence +
                ", montantQuotite=" + montantQuotite +
                ", total=" + total +
                ", augmentationTotale=" + augmentationTotale +
                ", dateContrat='" + dateContrat + '\'' +
                ", ProtectionJuridique=" + ProtectionJuridique +
                ", Batiment=" + Batiment +
                ", numAssurancePrec='" + numAssurancePrec + '\'' +
                '}';
    }
}