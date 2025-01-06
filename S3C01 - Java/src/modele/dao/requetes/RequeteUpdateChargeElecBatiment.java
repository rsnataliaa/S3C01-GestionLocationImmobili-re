package modele.dao.requetes;

import modele.ChargeElecBatiment;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteUpdateChargeElecBatiment extends Requete<ChargeElecBatiment> {

    @Override
    public String requete() {
        return "UPDATE SAE_ChargeElecBatiment SET MoisCharge = ? AND ValeurCharge = ? AND IDChargeBatiment = ?" +
                "   WHERE IDChargeBatiment = ?";
    }

    @Override
    public void parametres(PreparedStatement prSt, ChargeElecBatiment chargeElecBatiment) {
        if (chargeElecBatiment == null) {
            throw new IllegalArgumentException("La ChargeElecBatiment ne peux être vide");
        }
        try {
            prSt.setString(1, chargeElecBatiment.getMoisCharge());
            prSt.setFloat(2, chargeElecBatiment.getValeurCharge());
            prSt.setString(3, chargeElecBatiment.getChargeBatiment().getIDChargeBatiment());
            prSt.setString(4, chargeElecBatiment.getIDChargeElecBatiment());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
