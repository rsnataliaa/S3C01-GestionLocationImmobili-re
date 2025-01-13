package modele;

import java.util.Objects;

public class ChargeLocation {

    private String IDChargeLocation;
    private String DateCharge;
    private int NBMoisOccupation;
    private int NouvelIndice;
    private Integer AncienIndice;
    private Float consommation;
    private Float prixConso;
    private Float locationEau;
    private Float totalChargeEau;
    private Float montantOrdureMenagere;
    private Float montantElectricite;
    private Float montantEntretien;
    private Float totalCharges;
    private Float resteACharge;
    private Float nouvelleProvision;
    private String StatutRegularisation;

    private Bail Bail;
    private ChargeBatiment ChargeBatiment;


    public ChargeLocation(String iDChargeLocation, String dateCharge, int nbMois, int nouvelIndice, Integer ancienIndice,
                          String statutRegularisation, Bail bail, ChargeBatiment ChargeBatiment) {
        this.IDChargeLocation = iDChargeLocation;
        this.DateCharge = dateCharge;
        this.NBMoisOccupation = nbMois;
        this.NouvelIndice = nouvelIndice;
        this.AncienIndice = ancienIndice;
        this.consommation = null;
        this.prixConso = null;
        this.locationEau = null;
        this.totalChargeEau = null;
        this.montantOrdureMenagere = null;
        this.montantElectricite = null;
        this.montantEntretien = null;
        this.totalCharges = null;
        this.resteACharge = null;
        this.nouvelleProvision = null;
        this.StatutRegularisation = statutRegularisation;
        this.Bail = bail;
        this.ChargeBatiment = ChargeBatiment;
    }

    public String getIDChargeLocation() {
        return this.IDChargeLocation;
    }

    public String getDateCharge() {
        return this.DateCharge;
    }

    public int getNBMoisOccupation() {
        return this.NBMoisOccupation;
    }

    public int getNouvelIndice() {
        return this.NouvelIndice;
    }

    public Integer getAncienIndice() {
        return this.AncienIndice;
    }

    public Float getConsommation() {
        return consommation;
    }

    public Float getPrixConso() {
        return prixConso;
    }

    public Float getLocationEau() {
        return locationEau;
    }

    public Float getTotalChargeEau() {
        return totalChargeEau;
    }

    public Float getMontantOrdureMenagere() {
        return montantOrdureMenagere;
    }

    public Float getMontantElectricite() {
        return montantElectricite;
    }

    public Float getMontantEntretien() {
        return montantEntretien;
    }

    public Float getTotalCharges() {
        return totalCharges;
    }

    public Float getResteACharge() {
        return resteACharge;
    }

    public Float getNouvelleProvision() {
        return nouvelleProvision;
    }

    public String getStatutRegularisation() {
        return this.StatutRegularisation;
    }

    public Bail getBail() {
        return this.Bail;
    }

    public ChargeBatiment getChargeBatiment() {
        return this.ChargeBatiment;
    }

    public void setConsommation(Float consommation) {
        this.consommation = consommation;
    }

    public void setPrixConso(Float prixConso) {
        this.prixConso = prixConso;
    }

    public void setLocationEau(Float location) {
        this.locationEau = location;
    }

    public void setTotalChargeEau(Float totalChargeEau) {
        this.totalChargeEau = totalChargeEau;
    }

    public void setMontantOrdureMenagere(Float montantOrdureMenagere) {
        this.montantOrdureMenagere = montantOrdureMenagere;
    }

    public void setMontantElectricite(Float montantElectricite) {
        this.montantElectricite = montantElectricite;
    }

    public void setMontantEntretien(Float montantEntretien) {
        this.montantEntretien = montantEntretien;
    }

    public void setTotalCharges(Float totalCharges) {
        this.totalCharges = totalCharges;
    }

    public void setResteACharge(Float resteACharge) {
        this.resteACharge = resteACharge;
    }

    public void setNouvelleProvision(Float nouvelleProvision) {
        this.nouvelleProvision = nouvelleProvision;
    }
}
