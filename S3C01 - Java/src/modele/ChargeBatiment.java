package modele;

import javax.swing.plaf.basic.BasicMenuItemUI;

public class ChargeBatiment {

    private String IDChargeBatiment;
    private String AnneeCharge;
    private String FrequenceChargeElec;
    private Float MontantElectricite;
    private int TotalCotisationTaxeFonciere;
    private float MontantOrdureMenagere;
    private Float MontantADeclarer;
    private float Pourcentage;
    private Float MontantEntretien;
    private String FrequenceChargeEau;
    private Integer eauConsommation;
    private Float eauTotalFacture;
    private Float eauMontantBaseCompteur;
    private Float eauPrixMoyenConsommation;
    private String StatutRegularisationBatiment;

    private Batiment Batiment;


    public ChargeBatiment(String iDChargeBatiment, String anneeCharge, String frequenceChargeElec,
                          int totalCotisationTaxeFonciere, float montantOrdureMenagere, float pourcentage,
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
        return IDChargeBatiment;
    }

    public String getAnneeCharge() {
        return AnneeCharge;
    }

    public String getFrequenceChargeElec() {
        return FrequenceChargeElec;
    }

    public Float getMontantElectricite() {
        return MontantElectricite;
    }

    public int getTotalCotisationTaxeFonciere() {
        return TotalCotisationTaxeFonciere;
    }

    public float getMontantOrdureMenagere() {
        return MontantOrdureMenagere;
    }

    public Float getMontantADeclarer() {
        return MontantADeclarer;
    }

    public float getPourcentage() {
        return Pourcentage;
    }

    public Float getMontantEntretien() {
        return MontantEntretien;
    }

    public String getFrequenceChargeEau() {
        return FrequenceChargeEau;
    }

    public Integer getEauConsommation() {
        return eauConsommation;
    }

    public Float getEauTotalFacture() {
        return eauTotalFacture;
    }

    public Float getEauMontantBaseCompteur() {
        return eauMontantBaseCompteur;
    }

    public Float getEauPrixMoyenConsommation() {
        return eauPrixMoyenConsommation;
    }

    public String getStatutRegularisationBatiment() {
        return StatutRegularisationBatiment;
    }

    public Batiment getBatiment() {
        return Batiment;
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
        MontantADeclarer = montantADeclarer;
    }

    public void setMontantElectricite(Float montantElectricite) {
        MontantElectricite = montantElectricite;
    }

    public void setMontantEntretien(Float montantEntretien) {
        MontantEntretien = montantEntretien;
    }
}
