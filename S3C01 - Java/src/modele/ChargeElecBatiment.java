package modele;

public class ChargeElecBatiment {

    private String IDChargeElecBatiment;
    private String MoisCharge;
    private float ValeurCharge;
    private ChargeBatiment ChargeBatiment;

    public ChargeElecBatiment(String ID, String moisCharge, float valeurCharge, ChargeBatiment ChargeBatiment) {
        this.IDChargeElecBatiment = ID;
        this.MoisCharge = moisCharge;
        this.ValeurCharge = valeurCharge;
        this.ChargeBatiment = ChargeBatiment;
    }
}
