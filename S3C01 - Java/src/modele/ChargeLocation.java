package modele;

public class ChargeLocation {

    private String IDChargeLocation;
    private String DateCharge;
    private int NBMoisOccupation;
    private int NouvelIndice;
    private int AncienIndice;
    private Float Consommation;
    private Float PrixConso;
    private Float LocationEau;
    private Float TotalChargeEau;
    private Float MontantOrdureMenagere;
    private Float MontantElectricite;
    private Float MontantEntretien;
    private Float TotalCharges;
    private Float ResteACharge;
    private Float NouvelleProvision;
    private String StatutRegularisation;

    private Bail Bail;
    private ChargeBatiment ChargeBatiment;


    public ChargeLocation(String iDChargeLocation, String dateCharge, int nbMois, int nouvelIndice, int ancienIndice,
                          String statutRegularisation, Bail bail, ChargeBatiment ChargeBatiment) {
        this.IDChargeLocation = iDChargeLocation;
        this.DateCharge = dateCharge;
        this.NBMoisOccupation = nbMois;
        this.NouvelIndice = nouvelIndice;
        this.AncienIndice = ancienIndice;
        this.Consommation = null;
        this.PrixConso = null;
        this.LocationEau = null;
        this.TotalChargeEau = null;
        this.MontantOrdureMenagere = null;
        this.MontantElectricite = null;
        this.MontantEntretien = null;
        this.TotalCharges = null;
        this.ResteACharge = null;
        this.NouvelleProvision = null;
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

    public int getAncienIndice() {
        return this.AncienIndice;
    }

    public float getConsommation() {
        return this.Consommation;
    }

    public float getPrixConso() {
        return this.PrixConso;
    }

    public float getLocationEau() {
        return this.LocationEau;
    }

    public float getTotalChargeEau() {
        return this.TotalChargeEau;
    }

    public float getMontantOrdureMenagere() {
        return this.MontantOrdureMenagere;
    }

    public float getMontantElectricite() {
        return this.MontantElectricite;
    }

    public float getMontantEntretien() {
        return this.MontantEntretien;
    }

    public float getTotalCharges() {
        return this.TotalCharges;
    }

    public float getResteACharge() {
        return this.ResteACharge;
    }

    public float getNouvelleProvision() {
        return this.NouvelleProvision;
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
        this.Consommation = consommation;
    }

    public void setPrixConso(Float prixConso) {
        this.PrixConso = prixConso;
    }

    public void setLocationEau(Float location) {
        this.LocationEau = location;
    }

    public void setTotalChargeEau(Float totalChargeEau) {
        this.TotalChargeEau = totalChargeEau;
    }

    public void setMontantOrdureMenagere(Float montantOrdureMenagere) {
        this.MontantOrdureMenagere = montantOrdureMenagere;
    }

    public void setMontantElectricite(Float montantElectricite) {
        this.MontantElectricite = montantElectricite;
    }

    public void setMontantEntretien(Float montantEntretien) {
        this.MontantEntretien = montantEntretien;
    }

    public void setTotalCharges(Float totalCharges) {
        this.TotalCharges = totalCharges;
    }

    public void setResteACharge(Float resteACharge) {
        this.ResteACharge = resteACharge;
    }

    public void setNouvelleProvision(Float nouvelleProvision) {
        this.NouvelleProvision = nouvelleProvision;
    }
}
