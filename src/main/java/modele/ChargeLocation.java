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
    private Boolean CLActifON;

    private Bail Bail;
    private ChargeBatiment ChargeBatiment;


    public ChargeLocation(String iDChargeLocation, String dateCharge, int nbMois, int nouvelIndice, Integer ancienIndice,Bail bail, ChargeBatiment ChargeBatiment) {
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
        this.CLActifON = false;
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
        return this.consommation;
    }

    public Float getPrixConso() {
        return this.prixConso;
    }

    public Float getLocationEau() {
        return this.locationEau;
    }

    public Float getTotalChargeEau() {
        return this.totalChargeEau;
    }

    public Float getMontantOrdureMenagere() {
        return this.montantOrdureMenagere;
    }

    public Float getMontantElectricite() {
        return this.montantElectricite;
    }

    public Float getMontantEntretien() {
        return this.montantEntretien;
    }

    public Float getTotalCharges() {
        return this.totalCharges;
    }

    public Float getResteACharge() {
        return this.resteACharge;
    }

    public Float getNouvelleProvision() {
        return this.nouvelleProvision;
    }

    public Boolean getCLActifON() {
        return this.CLActifON;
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

    public void setCLActifON(Boolean CLActifON) {
        this.CLActifON = CLActifON;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof ChargeLocation that)) return false;
        return NouvelIndice == that.NouvelIndice &&
                Objects.equals(IDChargeLocation, that.IDChargeLocation) &&
                Objects.equals(DateCharge, that.DateCharge) &&
                Objects.equals(AncienIndice, that.AncienIndice) &&
                Bail.equals(that.Bail) &&
                ChargeBatiment.equals(that.ChargeBatiment);
    }

    @Override
    public int hashCode() {
        return Objects.hash(IDChargeLocation, DateCharge, NBMoisOccupation, NouvelIndice,
                AncienIndice, Bail, ChargeBatiment);
    }

    @Override
    public String toString() {
        return "ChargeLocation{" +
                "IDChargeLocation='" + IDChargeLocation + '\'' +
                ", DateCharge='" + DateCharge + '\'' +
                ", NBMoisOccupation=" + NBMoisOccupation +
                ", NouvelIndice=" + NouvelIndice +
                ", AncienIndice=" + AncienIndice +
                ", consommation=" + consommation +
                ", prixConso=" + prixConso +
                ", locationEau=" + locationEau +
                ", totalChargeEau=" + totalChargeEau +
                ", montantOrdureMenagere=" + montantOrdureMenagere +
                ", montantElectricite=" + montantElectricite +
                ", montantEntretien=" + montantEntretien +
                ", totalCharges=" + totalCharges +
                ", resteACharge=" + resteACharge +
                ", nouvelleProvision=" + nouvelleProvision +
                ", CLActifON=" + CLActifON +
                ", Bail=" + Bail +
                ", ChargeBatiment=" + ChargeBatiment +
                '}';
    }
}
