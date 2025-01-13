package modele;

import javax.swing.plaf.basic.BasicMenuItemUI;
import java.util.Objects;

public class ChargeBatiment {

    private String IDChargeBatiment;
    private String AnneeCharge;
    private String FrequenceChargeElec;
    private Float MontantElectricite;
    private Integer TotalCotisationTaxeFonciere;
    private Float MontantOrdureMenagere;
    private Float MontantADeclarer;
    private Float Pourcentage;
    private Float MontantEntretien;
    private String FrequenceChargeEau;
    private Integer eauConsommation;
    private Float eauTotalFacture;
    private Float eauMontantBaseCompteur;
    private Float eauPrixMoyenConsommation;
    private String StatutRegularisationBatiment;

    private Batiment Batiment;


    public ChargeBatiment(String iDChargeBatiment, String anneeCharge, String frequenceChargeElec,
                          Integer totalCotisationTaxeFonciere, Float montantOrdureMenagere, Float pourcentage,
                          String frequenceChargeEau, String statutRegularisationBatiment, Batiment Batiment) {
        this.IDChargeBatiment = iDChargeBatiment;
        this.AnneeCharge = anneeCharge;
        this.FrequenceChargeElec = frequenceChargeElec;
        this.MontantElectricite = null;
        this.TotalCotisationTaxeFonciere = totalCotisationTaxeFonciere;
        this.MontantOrdureMenagere = montantOrdureMenagere;
        this.MontantADeclarer = null;
        this.Pourcentage = pourcentage;
        this.MontantEntretien = null;
        this.FrequenceChargeEau = frequenceChargeEau;
        this.eauConsommation = null;
        this.eauTotalFacture = null;
        this.eauMontantBaseCompteur = null;
        this.eauPrixMoyenConsommation = null;
        this.StatutRegularisationBatiment = statutRegularisationBatiment;
        this.Batiment = Batiment;
    }

    public String getIDChargeBatiment() {
        return this.IDChargeBatiment;
    }

    public String getAnneeCharge() {
        return this.AnneeCharge;
    }

    public String getFrequenceChargeElec() {
        return this.FrequenceChargeElec;
    }

    public Float getMontantElectricite() {
        return this.MontantElectricite;
    }

    public Integer getTotalCotisationTaxeFonciere() {
        return this.TotalCotisationTaxeFonciere;
    }

    public Float getMontantOrdureMenagere() {
        return this.MontantOrdureMenagere;
    }

    public Float getMontantADeclarer() {
        return this.MontantADeclarer;
    }

    public Float getPourcentage() {
        return this.Pourcentage;
    }

    public Float getMontantEntretien() {
        return this.MontantEntretien;
    }

    public String getFrequenceChargeEau() {
        return this.FrequenceChargeEau;
    }

    public Integer getEauConsommation() {
        return this.eauConsommation;
    }

    public Float getEauTotalFacture() {
        return this.eauTotalFacture;
    }

    public Float getEauMontantBaseCompteur() {
        return this.eauMontantBaseCompteur;
    }

    public Float getEauPrixMoyenConsommation() {
        return this.eauPrixMoyenConsommation;
    }

    public String getStatutRegularisationBatiment() {
        return this.StatutRegularisationBatiment;
    }

    public Batiment getBatiment() {
        return this.Batiment;
    }

    public void setEauConsommation(Integer eauConsommation) {
        this.eauConsommation = eauConsommation;
    }

    public void setEauTotalFacture(Float eauTotalFacture) {
        this.eauTotalFacture = eauTotalFacture;
    }

    public void setEauMontantBaseCompteur(Float eauMontantBaseCompteur) {
        this.eauMontantBaseCompteur = eauMontantBaseCompteur;
    }

    public void setEauPrixMoyenConsommation(Float eauPrixMoyenConsommation) {
        this.eauPrixMoyenConsommation = eauPrixMoyenConsommation;
    }

    public void setMontantADeclarer(Float montantADeclarer) {
        this.MontantADeclarer = montantADeclarer;
    }

    public void setMontantElectricite(Float montantElectricite) {
        this.MontantElectricite = montantElectricite;
    }

    public void setMontantEntretien(Float montantEntretien) {
        this.MontantEntretien = montantEntretien;
    }

    @Override
    public boolean equals(final Object o) {
        if (!(o instanceof ChargeBatiment that)) return false;
        return Objects.equals(this.IDChargeBatiment, that.IDChargeBatiment) &&
                Objects.equals(this.AnneeCharge, that.AnneeCharge) &&
                Objects.equals(this.FrequenceChargeElec, that.FrequenceChargeElec) &&
                Objects.equals(this.TotalCotisationTaxeFonciere, that.TotalCotisationTaxeFonciere) &&
                Objects.equals(this.MontantOrdureMenagere, that.MontantOrdureMenagere) &&
                Objects.equals(this.Pourcentage, that.Pourcentage) &&
                Objects.equals(this.FrequenceChargeEau, that.FrequenceChargeEau) &&
                Objects.equals(this.StatutRegularisationBatiment, that.StatutRegularisationBatiment) &&
                Objects.equals(this.Batiment, that.Batiment);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.IDChargeBatiment, this.AnneeCharge, this.FrequenceChargeElec, this.MontantElectricite, this.TotalCotisationTaxeFonciere, this.MontantOrdureMenagere, this.MontantADeclarer, this.Pourcentage, this.MontantEntretien, this.FrequenceChargeEau, this.eauConsommation, this.eauTotalFacture, this.eauMontantBaseCompteur, this.eauPrixMoyenConsommation, this.StatutRegularisationBatiment, this.Batiment);
    }

    @Override
    public String toString() {
        return "ChargeBatiment{" +
                "IDChargeBatiment='" + IDChargeBatiment + '\'' +
                ", AnneeCharge='" + AnneeCharge + '\'' +
                ", FrequenceChargeElec='" + FrequenceChargeElec + '\'' +
                ", MontantElectricite=" + MontantElectricite +
                ", TotalCotisationTaxeFonciere=" + TotalCotisationTaxeFonciere +
                ", MontantOrdureMenagere=" + MontantOrdureMenagere +
                ", MontantADeclarer=" + MontantADeclarer +
                ", Pourcentage=" + Pourcentage +
                ", MontantEntretien=" + MontantEntretien +
                ", FrequenceChargeEau='" + FrequenceChargeEau + '\'' +
                ", eauConsommation=" + eauConsommation +
                ", eauTotalFacture=" + eauTotalFacture +
                ", eauMontantBaseCompteur=" + eauMontantBaseCompteur +
                ", eauPrixMoyenConsommation=" + eauPrixMoyenConsommation +
                ", StatutRegularisationBatiment='" + StatutRegularisationBatiment + '\'' +
                ", Batiment=" + Batiment +
                '}';
    }
}
