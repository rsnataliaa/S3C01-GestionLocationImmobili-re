package modele.dao.requetes;

import modele.ChargeLocation;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteCreateChargeLocation extends Requete<ChargeLocation> {

    @Override
    public String requete() {
        return "INSERT INTO SAE_ChargeLocation (IDChargeLocation, dateCharge, NbMoisOccupation, NouvelIndice, AncienIndice, " +
                "   StatutRegularisationLocation, IDChargeBatiment, IDContrat) VALUES (?,?,?,?,?,?,?,?)";
    }

    @Override
    public void parametres(PreparedStatement prSt, ChargeLocation chargeLocation) {
        if (chargeLocation == null) {
            throw new IllegalArgumentException("La ChargeLocation ne peux être vide");
        }
        try {
            prSt.setString(1, chargeLocation.getIDChargeLocation());
            prSt.setString(2, chargeLocation.getDateCharge());
            prSt.setInt(3, chargeLocation.getNBMoisOccupation());
            prSt.setInt(4, chargeLocation.getNouvelIndice());
            prSt.setInt(5, chargeLocation.getAncienIndice());
            prSt.setString(6, chargeLocation.getStatutRegularisation());
            prSt.setString(7, chargeLocation.getChargeBatiment().getIDChargeBatiment());
            prSt.setString(8, chargeLocation.getBail().getIDContrat());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
