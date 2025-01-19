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
        if (o == null || getClass() != o.getClass()) return false;
        ChargeLocation that = (ChargeLocation) o;
        return NBMoisOccupation == that.NBMoisOccupation && NouvelIndice == that.NouvelIndice && Objects.equals(IDChargeLocation, that.IDChargeLocation) && Objects.equals(DateCharge, that.DateCharge) && Objects.equals(AncienIndice, that.AncienIndice) && Objects.equals(consommation, that.consommation) && Objects.equals(prixConso, that.prixConso) && Objects.equals(locationEau, that.locationEau) && Objects.equals(totalChargeEau, that.totalChargeEau) && Objects.equals(montantOrdureMenagere, that.montantOrdureMenagere) && Objects.equals(montantElectricite, that.montantElectricite) && Objects.equals(montantEntretien, that.montantEntretien) && Objects.equals(totalCharges, that.totalCharges) && Objects.equals(resteACharge, that.resteACharge) && Objects.equals(nouvelleProvision, that.nouvelleProvision) && Objects.equals(CLActifON, that.CLActifON) && Objects.equals(Bail, that.Bail) && Objects.equals(ChargeBatiment, that.ChargeBatiment);
    }

    @Override
    public int hashCode() {
        return Objects.hash(IDChargeLocation, DateCharge, NBMoisOccupation, NouvelIndice, AncienIndice, consommation, prixConso, locationEau, totalChargeEau, montantOrdureMenagere, montantElectricite, montantEntretien, totalCharges, resteACharge, nouvelleProvision, CLActifON, Bail, ChargeBatiment);
    }
}
