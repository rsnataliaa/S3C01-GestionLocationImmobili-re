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
        return this.IDChargeBatiment;
    }

    public String getAnneeCharge() {
        return this.AnneeCharge;
    }

    public String getFrequenceChargeElec() {
        return this.FrequenceChargeElec;
    }

    public float getMontantElectricite() {
        return this.MontantElectricite;
    }

    public int getTotalCotisationTaxeFonciere() {
        return this.TotalCotisationTaxeFonciere;
    }

    public float getMontantOrdureMenagere() {
        return this.MontantOrdureMenagere;
    }

    public float getMontantADeclarer() {
        return this.MontantADeclarer;
    }

    public float getPourcentage() {
        return this.Pourcentage;
    }

    public float getMontantEntretien() {
        return this.MontantEntretien;
    }

    public String getFrequenceChargeEau() {
        return this.FrequenceChargeEau;
    }

    public int getEauConsommation() {
        return this.eauConsommation;
    }

    public float getEauTotalFacture() {
        return this.eauTotalFacture;
    }

    public float getEauMontantBaseCompteur() {
        return this.eauMontantBaseCompteur;
    }

    public float getEauPrixMoyenConsommation() {
        return this.eauPrixMoyenConsommation;
    }

    public String getStatutRegularisationBatiment() {
        return this.StatutRegularisationBatiment;
    }

    public Batiment getBatiment() {
        return this.Batiment;
    }

    public void setEauConsommation(int eauConsommation) {
        this.eauConsommation = eauConsommation;
    }

    public void setEauTotalFacture(float eauTotalFacture) {
        this.eauTotalFacture = eauTotalFacture;
    }

    public void setEauMontantBaseCompteur(float eauMontantBaseCompteur) {
        this.eauMontantBaseCompteur = eauMontantBaseCompteur;
    }

    public void setEauPrixMoyenConsommation(float eauPrixMoyenConsommation) {
        this.eauPrixMoyenConsommation = eauPrixMoyenConsommation;
    }

    public void setMontantADeclarer(float montantADeclarer) {
        this.MontantADeclarer = montantADeclarer;
    }

    public void setMontantElectricite(float montantElectricite) {
        this.MontantElectricite = montantElectricite;
    }

    public void setMontantEntretien(float montantEntretien) {
        this.MontantEntretien = montantEntretien;
    }
}
