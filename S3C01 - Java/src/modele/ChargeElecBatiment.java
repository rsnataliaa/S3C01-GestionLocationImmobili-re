package modele;

public class ChargeElecBatiment {

    private String MoisCharge;
    private float ValeurCharge;
    private String IDChargeBatiment;

    public ChargeElecBatiment(String moisCharge, float valeurCharge, ChargeBatiment ChargeBatiment) {
        this.MoisCharge = moisCharge;
        this.ValeurCharge = valeurCharge;
        this.IDChargeBatiment = ChargeBatiment.getIDChargeBatiment();
    }
}
