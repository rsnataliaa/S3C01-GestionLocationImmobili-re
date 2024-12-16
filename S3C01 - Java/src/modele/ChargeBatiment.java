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

    /**
     * @param IDChargeBatiment the IDChargeBatiment to set
     */
    public void setIDChargeBatiment(String IDChargeBatiment) {
        this.IDChargeBatiment = IDChargeBatiment;
    }

    /**
     * @return String return the AnneeCharge
     */
    public String getAnneeCharge() {
        return AnneeCharge;
    }

    /**
     * @param AnneeCharge the AnneeCharge to set
     */
    public void setAnneeCharge(String AnneeCharge) {
        this.AnneeCharge = AnneeCharge;
    }

    /**
     * @return String return the FrequenceChargeElec
     */
    public String getFrequenceChargeElec() {
        return FrequenceChargeElec;
    }

    /**
     * @param FrequenceChargeElec the FrequenceChargeElec to set
     */
    public void setFrequenceChargeElec(String FrequenceChargeElec) {
        this.FrequenceChargeElec = FrequenceChargeElec;
    }

    /**
     * @return Float return the MontantElectricite
     */
    public Float getMontantElectricite() {
        return MontantElectricite;
    }

    /**
     * @param MontantElectricite the MontantElectricite to set
     */
    public void setMontantElectricite(Float MontantElectricite) {
        this.MontantElectricite = MontantElectricite;
    }

    /**
     * @return int return the TotalCotisationTaxeFonciere
     */
    public int getTotalCotisationTaxeFonciere() {
        return TotalCotisationTaxeFonciere;
    }

    /**
     * @param TotalCotisationTaxeFonciere the TotalCotisationTaxeFonciere to set
     */
    public void setTotalCotisationTaxeFonciere(int TotalCotisationTaxeFonciere) {
        this.TotalCotisationTaxeFonciere = TotalCotisationTaxeFonciere;
    }

    /**
     * @return float return the MontantOrdureMenagere
     */
    public float getMontantOrdureMenagere() {
        return MontantOrdureMenagere;
    }

    /**
     * @param MontantOrdureMenagere the MontantOrdureMenagere to set
     */
    public void setMontantOrdureMenagere(float MontantOrdureMenagere) {
        this.MontantOrdureMenagere = MontantOrdureMenagere;
    }

    /**
     * @return Float return the MontantADeclarer
     */
    public Float getMontantADeclarer() {
        return MontantADeclarer;
    }

    /**
     * @param MontantADeclarer the MontantADeclarer to set
     */
    public void setMontantADeclarer(Float MontantADeclarer) {
        this.MontantADeclarer = MontantADeclarer;
    }

    /**
     * @return float return the Pourcentage
     */
    public float getPourcentage() {
        return Pourcentage;
    }

    /**
     * @param Pourcentage the Pourcentage to set
     */
    public void setPourcentage(float Pourcentage) {
        this.Pourcentage = Pourcentage;
    }

    /**
     * @return Float return the MontantEntretien
     */
    public Float getMontantEntretien() {
        return MontantEntretien;
    }

    /**
     * @param MontantEntretien the MontantEntretien to set
     */
    public void setMontantEntretien(Float MontantEntretien) {
        this.MontantEntretien = MontantEntretien;
    }

    /**
     * @return String return the FrequenceChargeEau
     */
    public String getFrequenceChargeEau() {
        return FrequenceChargeEau;
    }

    /**
     * @param FrequenceChargeEau the FrequenceChargeEau to set
     */
    public void setFrequenceChargeEau(String FrequenceChargeEau) {
        this.FrequenceChargeEau = FrequenceChargeEau;
    }

    /**
     * @return Integer return the eauConsommation
     */
    public Integer getEauConsommation() {
        return eauConsommation;
    }

    /**
     * @param eauConsommation the eauConsommation to set
     */
    public void setEauConsommation(Integer eauConsommation) {
        this.eauConsommation = eauConsommation;
    }

    /**
     * @return Float return the eauTotalFacture
     */
    public Float getEauTotalFacture() {
        return eauTotalFacture;
    }

    /**
     * @param eauTotalFacture the eauTotalFacture to set
     */
    public void setEauTotalFacture(Float eauTotalFacture) {
        this.eauTotalFacture = eauTotalFacture;
    }

    /**
     * @return Float return the eauMontantBaseCompteur
     */
    public Float getEauMontantBaseCompteur() {
        return eauMontantBaseCompteur;
    }

    /**
     * @param eauMontantBaseCompteur the eauMontantBaseCompteur to set
     */
    public void setEauMontantBaseCompteur(Float eauMontantBaseCompteur) {
        this.eauMontantBaseCompteur = eauMontantBaseCompteur;
    }

    /**
     * @return Float return the eauPrixMoyenConsommation
     */
    public Float getEauPrixMoyenConsommation() {
        return eauPrixMoyenConsommation;
    }

    /**
     * @param eauPrixMoyenConsommation the eauPrixMoyenConsommation to set
     */
    public void setEauPrixMoyenConsommation(Float eauPrixMoyenConsommation) {
        this.eauPrixMoyenConsommation = eauPrixMoyenConsommation;
    }

    /**
     * @return String return the StatutRegularisationBatiment
     */
    public String getStatutRegularisationBatiment() {
        return StatutRegularisationBatiment;
    }

    /**
     * @param StatutRegularisationBatiment the StatutRegularisationBatiment to set
     */
    public void setStatutRegularisationBatiment(String StatutRegularisationBatiment) {
        this.StatutRegularisationBatiment = StatutRegularisationBatiment;
    }

    /**
     * @param IDBatiment the IDBatiment to set
     */
    public void setIDBatiment(String IDBatiment) {
        this.IDBatiment = IDBatiment;
    }

}
