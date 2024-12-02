package modele;

public class ChargeElecBatiment {
	
	private String MoisCharge;
	private double ValeurCharge;
	private String IDChargeBatiment;
	
	public ChargeElecBatiment(String moisCharge, double valeurCharge, ChargeBatiment ChargeBatiment) {
		this.MoisCharge = moisCharge;
		this.ValeurCharge = valeurCharge;
		this.IDChargeBatiment = ChargeBatiment.getIDChargeBatiment();
	}
}
