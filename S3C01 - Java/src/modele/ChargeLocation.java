package modele;

public class ChargeLocation {

    private String IDChargeLocation;
    private String DateCharge;
    private int NouvelIndice;
    private int AncienIndice;
    private Float Consommation;
    private Float PrixConso;
    private Float Location;
    private Float TotalChargeEau;
    private Float MontantOrdureMenagere;
    private Float MontantElectricite;
    private Float MontantEntretien;
    private Float TotalCharges;
    private Float ResteACharge;
    private Float NouvelleProvision;
    private String StatutRegularisation;

    private String IDContrat;
    private String IDChargeBatiment;


    public ChargeLocation(String iDChargeLocation, String dateCharge, int nouvelIndice, int ancienIndice,
                          String statutRegularisation, Bail bail, ChargeBatiment ChargeBatiment) {
        this.IDChargeLocation = iDChargeLocation;
        this.DateCharge = dateCharge;
        this.NouvelIndice = nouvelIndice;
        this.AncienIndice = ancienIndice;
        this.Consommation = null;
        this.PrixConso = null;
        this.Location = null;
        this.TotalChargeEau = null;
        this.MontantOrdureMenagere = null;
        this.MontantElectricite = null;
        this.MontantEntretien = null;
        this.TotalCharges = null;
        this.ResteACharge = null;
        this.NouvelleProvision = null;
        this.StatutRegularisation = statutRegularisation;
        this.IDContrat = bail.getIDContrat();
        this.IDChargeBatiment = ChargeBatiment.getIDChargeBatiment();
    }
}
