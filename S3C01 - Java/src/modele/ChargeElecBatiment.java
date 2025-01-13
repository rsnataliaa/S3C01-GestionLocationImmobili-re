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

    public String getIDChargeElecBatiment() {
        return this.IDChargeElecBatiment;
    }

    public String getMoisCharge() {
        return this.MoisCharge;
    }

    public float getValeurCharge() {
        return this.ValeurCharge;
    }

    public ChargeBatiment getChargeBatiment() {
        return this.ChargeBatiment;
    }

    /* // Mise en attente d'un cas d'utilisation

    public void setMoisCharge(String moisCharge) {
        char[] char_table = moisCharge.toLowerCase().toCharArray();
        char_table[0]=Character.toUpperCase(char_table[0]);
        moisCharge = new String(char_table);
        this.MoisCharge = moisCharge;
    }

    public void setValeurCharge(float valeurCharge) {
        this.ValeurCharge = valeurCharge;
    }
    */
}
