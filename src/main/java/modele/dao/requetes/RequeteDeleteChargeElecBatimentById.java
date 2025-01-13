package modele.dao.requetes;

import modele.ChargeElecBatiment;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteDeleteChargeElecBatimentById extends Requete<ChargeElecBatiment> {

    @Override
    public String requete() {
        return "DELETE FROM SAE_ChargeElecBatiment WHERE IDChargeElec = ?";
    }

    @Override
    public void parametres(PreparedStatement prSt, ChargeElecBatiment chargeElecBatiment) {
        if (chargeElecBatiment == null) {
            throw new IllegalArgumentException("La ChargeElecBatiment ne peux être vide");
        }
        try {
            prSt.setString(1, chargeElecBatiment.getIDChargeElecBatiment());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
