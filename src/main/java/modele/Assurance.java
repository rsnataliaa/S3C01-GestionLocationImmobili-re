package modele;

import modele.dao.DaoAssurance;
import modele.dao.requetes.RequeteSelectAssuranceById;

import java.util.Objects;

public class Assurance {

    private String numContrat;
    private Float Prime;
    private Float quotiteJurisprudence;
    private Boolean assuranceActifON;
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
        assuranceActifON = false;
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

    public void setNumContrat(String numContrat) {
        this.numContrat = numContrat;
    }

    public void setPrime(Float prime) {
        Prime = prime;
    }

    public void setQuotiteJurisprudence(Float quotiteJurisprudence) {
        this.quotiteJurisprudence = quotiteJurisprudence;
    }

    public Boolean getAssuranceActifON() {
        return assuranceActifON;
    }
    public void setAssuranceActifON(Boolean assuranceActifON) {
        this.assuranceActifON = assuranceActifON;
    }

    public Float getAugmentationTotale() {
        return augmentationTotale;
    }

    public void setDateContrat(String dateContrat) {
        this.dateContrat = dateContrat;
    }

    public void setProtectionJuridique(modele.ProtectionJuridique protectionJuridique) {
        ProtectionJuridique = protectionJuridique;
    }

    public void setBatiment(modele.Batiment batiment) {
        Batiment = batiment;
    }

    public void setNumAssurancePrec(String numAssurancePrec) {
        this.numAssurancePrec = numAssurancePrec;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Assurance assurance = (Assurance) o;
        return Objects.equals(numContrat, assurance.numContrat) && Objects.equals(Prime, assurance.Prime) && Objects.equals(quotiteJurisprudence, assurance.quotiteJurisprudence) && Objects.equals(assuranceActifON, assurance.assuranceActifON) && Objects.equals(dateContrat, assurance.dateContrat) && Objects.equals(ProtectionJuridique, assurance.ProtectionJuridique) && Objects.equals(Batiment, assurance.Batiment) && Objects.equals(numAssurancePrec, assurance.numAssurancePrec);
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



    @Override
    public int hashCode() {
        return Objects.hash(this.numContrat, this.Prime, this.quotiteJurisprudence, this.montantQuotite, this.total, this.augmentationTotale, this.dateContrat, this.ProtectionJuridique, this.Batiment, this.numAssurancePrec);
    }
}