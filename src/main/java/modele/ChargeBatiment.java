package modele;

import java.util.Objects;

public class ChargeBatiment {

    private String IDChargeBatiment;
    private String AnneeCharge;
    private int FrequenceChargeElec;
    private Float MontantElectricite;
    private Integer TotalCotisationTaxeFonciere;
    private Float MontantOrdureMenagere;
    private Float MontantADeclarer;
    private Float Pourcentage;
    private Float MontantEntretien;
    private int FrequenceChargeEau;
    private Integer eauConsommation;
    private Float eauTotalFacture;
    private Float eauMontantBaseCompteur;
    private Float eauPrixMoyenConsommation;
    private boolean CBActifON;

    private Batiment Batiment;


    public ChargeBatiment(String iDChargeBatiment, String anneeCharge, int frequenceChargeElec,
                          Integer totalCotisationTaxeFonciere, Float montantOrdureMenagere, Float pourcentage,
                          int frequenceChargeEau, boolean statut, Batiment Batiment) {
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
        this.CBActifON = statut;
        this.Batiment = Batiment;
    }

    public String getIDChargeBatiment() {
        return this.IDChargeBatiment;
    }

    public String getAnneeCharge() {
        return this.AnneeCharge;
    }

    public int getFrequenceChargeElec() {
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

    public int getFrequenceChargeEau() {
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

    public boolean getCBActifON() {
        return this.CBActifON;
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
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ChargeBatiment that = (ChargeBatiment) o;
        return FrequenceChargeElec == that.FrequenceChargeElec &&
                FrequenceChargeEau == that.FrequenceChargeEau &&
                Objects.equals(IDChargeBatiment, that.IDChargeBatiment) &&
                Objects.equals(AnneeCharge, that.AnneeCharge) &&
                Objects.equals(TotalCotisationTaxeFonciere, that.TotalCotisationTaxeFonciere) &&
                Objects.equals(MontantOrdureMenagere, that.MontantOrdureMenagere) &&
                Objects.equals(Pourcentage, that.Pourcentage) &&
                Batiment.equals(that.Batiment);
    }

    @Override
    public int hashCode() {
        return Objects.hash(IDChargeBatiment, AnneeCharge, FrequenceChargeElec, TotalCotisationTaxeFonciere,
                MontantOrdureMenagere, Pourcentage, FrequenceChargeEau, CBActifON, Batiment);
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
                ", Statut actif ? ='" + CBActifON + '\'' +
                ", Batiment=" + Batiment.toString() +
                '}';
    }
}
