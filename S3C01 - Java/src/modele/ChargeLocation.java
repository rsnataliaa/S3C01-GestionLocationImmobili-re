package modele;

public class ChargeLocation {
	
	private String IDChargeLocation;
	private String DateCharge;
	private int NouvelIndice;
	private int AncienIndice;
	private double Consommation;
	private double PrixConso;
	private double Location;
	private double TotalChargeEau;
	private double MontantOrdureMenagere;
	private double MontantElectricite;
	private double MontantEntretien;
	private double TotalCharges;
	private double ResteACharge;
	private double NouvelleProvision;
	private String StatutRegularisation;
	
	private String IDContrat;
	private String IDChargeBatiment;
	
	
	// TODO À re-travailler (totalCharge = totalChargeEau + montantElec + ...)
	public ChargeLocation(String iDChargeLocation, String dateCharge, int nouvelIndice, int ancienIndice,
			double consommation, double prixConso, double location, double totalChargeEau, double montantOrdureMenagere,
			double montantElectricite, double montantEntretien, double totalCharges, double resteACharge,
			double nouvelleProvision, String statutRegularisation, Bail bail, ChargeBatiment ChargeBatiment) {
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
