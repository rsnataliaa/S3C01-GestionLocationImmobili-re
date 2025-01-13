package modele.dao.requetes;

import modele.ChargeLocation;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteDeleteChargeLocationById extends Requete<ChargeLocation> {

    @Override
    public String requete() {
        return "DELETE FROM SAE_ChargeLocation WHERE IDChargeLocation = ?";
    }

    @Override
    public void parametres(PreparedStatement prSt, ChargeLocation chargeLocation) {
        if (chargeLocation == null) {
            throw new IllegalArgumentException("La ChargeLocation ne peux être vide");
        }
        try {
            prSt.setString(1, chargeLocation.getIDChargeLocation());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
