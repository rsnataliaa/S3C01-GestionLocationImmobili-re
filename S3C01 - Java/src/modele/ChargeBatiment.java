package modele;

public class ChargeBatiment {
	
	private String IDChargeBatiment;
	private String AnneeCharge;
	private String FrequenceChargeElec;
	private float MontantElectricite;
	private int TotalCotisationTaxeFonciere;
	private float MontantOrdureMenagere;
	private float MontantADeclarer;
	private float Pourcentage;
	private float MontantEntretien;
	private String FrequenceChargeEau;
	private int eauConsommation;
	private float eauTotalFacture;
	private float eauMontantBaseCompteur;
	private float eauPrixMoyenConsommation;
	private String StatutRegularisationBatiment;
	
	private String IDBatiment;

	
	public ChargeBatiment(String iDChargeBatiment, String anneeCharge, String frequenceChargeElec,
			float montantElectricite, int totalCotisationTaxeFonciere, float montantOrdureMenagere,
			float montantADeclarer, float pourcentage, float montantEntretien, String frequenceChargeEau,
			int eauConsommation, float eauTotalFacture, float eauMontantBaseCompteur, float eauPrixMoyenConsommation,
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
