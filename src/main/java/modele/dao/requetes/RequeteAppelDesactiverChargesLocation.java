package modele.dao.requetes;

import modele.ChargeLocation;

import java.sql.CallableStatement;
import java.sql.SQLException;

public class RequeteAppelDesactiverChargesLocation extends Requete<ChargeLocation> {

    @Override
    public String requete() {
        return "{call desactiverChargesLocation(?, ?)}";
    }

    @Override
    public void parametres(CallableStatement csSt, ChargeLocation chargeLocation) {
        if (chargeLocation == null) {
            throw new IllegalArgumentException("Le paramètre ne peux être vide");
        }
        try {
            csSt.setString(1, chargeLocation.getIDChargeLocation());
            csSt.setString(2, chargeLocation.getBail().getIDContrat());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
