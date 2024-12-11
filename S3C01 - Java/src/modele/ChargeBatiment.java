package modele;

public class ChargeBatiment {
	
	private String IDChargeBatiment;
	private String AnneeCharge;
	private String FrequenceChargeElec;
	private double MontantElectricite;
	private int TotalCotisationTaxeFonciere;
	private double MontantOrdureMenagere;
	private double MontantADeclarer;
	private double Pourcentage;
	private double MontantEntretien;
	private String FrequenceChargeEau;
	private int eauConsommation;
	private double eauTotalFacture;
	private double eauMontantBaseCompteur;
	private double eauPrixMoyenConsommation;
	private String StatutRegularisationBatiment;
	
	private String IDBatiment;

	
	public ChargeBatiment(String iDChargeBatiment, String anneeCharge, String frequenceChargeElec,
			double montantElectricite, int totalCotisationTaxeFonciere, double montantOrdureMenagere,
			double montantADeclarer, double pourcentage, double montantEntretien, String frequenceChargeEau,
			int eauConsommation, double eauTotalFacture, double eauMontantBaseCompteur, double eauPrixMoyenConsommation,
			String statutRegularisationBatiment, Batiment Batiment) {
		this.IDChargeBatiment = iDChargeBatiment;
		this.AnneeCharge = anneeCharge;
		this.FrequenceChargeElec = frequenceChargeElec;
		this.MontantElectricite = montantElectricite;
		this.TotalCotisationTaxeFonciere = totalCotisationTaxeFonciere;
		this.MontantOrdureMenagere = montantOrdureMenagere;
		this.MontantADeclarer = montantADeclarer;
		this.Pourcentage = pourcentage;
		this.MontantEntretien = montantEntretien;
		this.FrequenceChargeEau = frequenceChargeEau;
		this.eauConsommation = eauConsommation;
		this.eauTotalFacture = eauTotalFacture;
		this.eauMontantBaseCompteur = eauMontantBaseCompteur;
		this.eauPrixMoyenConsommation = eauPrixMoyenConsommation;
		this.StatutRegularisationBatiment = statutRegularisationBatiment;
		this.IDBatiment = Batiment.getIDBatiment();
	}
	
	public String getIDChargeBatiment() {
		return this.IDChargeBatiment;
	}
}
