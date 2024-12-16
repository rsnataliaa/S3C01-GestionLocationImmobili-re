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
}
