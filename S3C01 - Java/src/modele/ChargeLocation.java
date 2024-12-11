package modele;

public class ChargeLocation {

    private String IDChargeLocation;
    private String DateCharge;
    private int NouvelIndice;
    private int AncienIndice;
    private float Consommation;
    private float PrixConso;
    private float Location;
    private float TotalChargeEau;
    private float MontantOrdureMenagere;
    private float MontantElectricite;
    private float MontantEntretien;
    private float TotalCharges;
    private float ResteACharge;
    private float NouvelleProvision;
    private String StatutRegularisation;

    private String IDContrat;
    private String IDChargeBatiment;


    // TODO À re-travailler (totalCharge = totalChargeEau + montantElec + ...)
    public ChargeLocation(String iDChargeLocation, String dateCharge, int nouvelIndice, int ancienIndice,
                          float consommation, float prixConso, float location, float totalChargeEau, float montantOrdureMenagere,
                          float montantElectricite, float montantEntretien, float totalCharges, float resteACharge,
                          float nouvelleProvision, String statutRegularisation, Bail bail, ChargeBatiment ChargeBatiment) {
        super();
        this.IDChargeLocation = iDChargeLocation;
        this.DateCharge = dateCharge;
        this.NouvelIndice = nouvelIndice;
        this.AncienIndice = ancienIndice;
        this.Consommation = consommation;
        this.PrixConso = prixConso;
        this.Location = location;
        this.TotalChargeEau = totalChargeEau;
        this.MontantOrdureMenagere = montantOrdureMenagere;
        this.MontantElectricite = montantElectricite;
        this.MontantEntretien = montantEntretien;
        this.TotalCharges = totalCharges;
        this.ResteACharge = resteACharge;
        this.NouvelleProvision = nouvelleProvision;
        this.StatutRegularisation = statutRegularisation;
        this.IDContrat = bail.getIDContrat();
        this.IDChargeBatiment = ChargeBatiment.getIDChargeBatiment();
    }
}
