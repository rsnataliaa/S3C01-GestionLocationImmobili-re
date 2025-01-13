package modele.dao.requetes;

import modele.ChargeElecBatiment;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteCreateChargeElecBatiment extends Requete<ChargeElecBatiment> {

    @Override
    public String requete() {
        return "INSERT INTO SAE_ChargeElecBatiment (IDChargeElec, MoisCharge, ValeurCharge, IDChargeBatiment) " +
                "   VALUES (?, ?, ?, ?)";
    }

    @Override
    public void parametres(PreparedStatement prSt, ChargeElecBatiment chargeElecBatiment) {
        if (chargeElecBatiment == null) {
            throw new IllegalArgumentException("La ChargeElecBatiment ne peux être vide");
        }
        try {
            prSt.setString(1, chargeElecBatiment.getIDChargeElecBatiment());
            prSt.setString(2, chargeElecBatiment.getMoisCharge());
            prSt.setFloat(3, chargeElecBatiment.getValeurCharge());
            prSt.setString(4, chargeElecBatiment.getChargeBatiment().getIDChargeBatiment());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
