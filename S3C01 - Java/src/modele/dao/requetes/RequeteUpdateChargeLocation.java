package modele.dao.requetes;

import modele.ChargeLocation;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteUpdateChargeLocation extends Requete<ChargeLocation> {

    @Override
    public String requete() {
        return "UPDATE FROM SAE_ChargeLocation SET dateCharge = ? AND NbMoisOccupation = ? AND NouvelIndice = ? AND " +
                "   AncienIndice = ? AND consommation = ? AND prixConso = ? AND locationEau = ? AND totalChargeEau = ? " +
                "   AND ordureMenagere = ? AND electricite = ? AND entretien = ? AND totalCharge = ? AND " +
                "   resteACharge = ? AND nouvelleProvision = ? AND StatutRegularisationLocation = ? AND " +
                "   IDChargeBatiment = ? AND IDContrat = ?" +
                "   WHERE IDChargeLocation = ?";
    }

    @Override
    public void parametres(PreparedStatement prSt, ChargeLocation chargeLocation) {
        if (chargeLocation == null) {
            throw new IllegalArgumentException("La ChargeLocation ne peux être vide");
        }
        try {
            prSt.setString(1, chargeLocation.getDateCharge());
            prSt.setInt(2, chargeLocation.getNBMoisOccupation());
            prSt.setInt(3, chargeLocation.getNouvelIndice());
            prSt.setInt(4, chargeLocation.getAncienIndice());
            prSt.setFloat(5, chargeLocation.getConsommation());
            prSt.setFloat(6, chargeLocation.getPrixConso());
            prSt.setFloat(7, chargeLocation.getLocationEau());
            prSt.setFloat(8, chargeLocation.getTotalChargeEau());
            prSt.setFloat(9, chargeLocation.getMontantOrdureMenagere());
            prSt.setFloat(10, chargeLocation.getMontantElectricite());
            prSt.setFloat(11, chargeLocation.getMontantEntretien());
            prSt.setFloat(12, chargeLocation.getTotalCharges());
            prSt.setFloat(13, chargeLocation.getResteACharge());
            prSt.setFloat(14, chargeLocation.getNouvelleProvision());
            prSt.setString(15, chargeLocation.getStatutRegularisation());
            prSt.setString(16, chargeLocation.getChargeBatiment().getIDChargeBatiment());
            prSt.setString(17, chargeLocation.getBail().getIDContrat());
            prSt.setString(18, chargeLocation.getIDChargeLocation());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
