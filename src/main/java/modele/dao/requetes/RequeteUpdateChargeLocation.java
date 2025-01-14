package modele.dao.requetes;

import modele.ChargeLocation;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteUpdateChargeLocation extends Requete<ChargeLocation> {

    @Override
    public String requete() {
        return "UPDATE SAE_ChargeLocation SET dateCharge = ? , NbMoisOccupation = ? , NouvelIndice = ? , " +
                "   AncienIndice = ? , consommation = ? , prixConso = ? , locationEau = ? , totalChargeEau = ? , " +
                "   ordureMenagere = ? , electricite = ? , entretien = ? , totalCharge = ? , " +
                "   resteACharge = ? , nouvelleProvision = ? , CLActifON = ? , " +
                "   IDChargeBatiment = ? , IDContrat = ?" +
                "   WHERE IDChargeLocation = ?";
    }

    @Override
    public void parametres(PreparedStatement prSt, ChargeLocation chargeLocation) {
        if (chargeLocation == null) {
            throw new IllegalArgumentException("La ChargeLocation ne peux être vide");
        }
        try {
            prSt.setDate(1, Date.valueOf(chargeLocation.getDateCharge()));
            prSt.setInt(2, chargeLocation.getNBMoisOccupation());
            prSt.setInt(3, chargeLocation.getNouvelIndice());
            if (chargeLocation.getAncienIndice() == null) {
                prSt.setNull(4, java.sql.Types.INTEGER);
            } else {
                prSt.setInt(4, chargeLocation.getAncienIndice());
            }
            if (chargeLocation.getConsommation() == null) {
                prSt.setNull(5, java.sql.Types.FLOAT);
            } else {
                prSt.setFloat(5, chargeLocation.getConsommation());
            }
            if (chargeLocation.getPrixConso() == null) {
                prSt.setNull(6, java.sql.Types.FLOAT);
            } else {
                prSt.setFloat(6, chargeLocation.getPrixConso());
            }
            if (chargeLocation.getLocationEau() == null) {
                prSt.setNull(7, java.sql.Types.FLOAT);
            } else {
                prSt.setFloat(7, chargeLocation.getLocationEau());
            }
            if (chargeLocation.getTotalChargeEau() == null) {
                prSt.setNull(8, java.sql.Types.FLOAT);
            } else {
                prSt.setFloat(8, chargeLocation.getTotalChargeEau());
            }
            if (chargeLocation.getMontantOrdureMenagere() == null) {
                prSt.setNull(9, java.sql.Types.FLOAT);
            } else {
                prSt.setFloat(9, chargeLocation.getMontantOrdureMenagere());
            }
            if (chargeLocation.getMontantElectricite() == null) {
                prSt.setNull(10, java.sql.Types.FLOAT);
            } else {
                prSt.setFloat(10, chargeLocation.getMontantElectricite());
            }
            if (chargeLocation.getMontantEntretien() == null) {
                prSt.setNull(11, java.sql.Types.FLOAT);
            } else {
                prSt.setFloat(11, chargeLocation.getMontantEntretien());
            }
            if (chargeLocation.getTotalCharges() == null) {
                prSt.setNull(12, java.sql.Types.FLOAT);
            } else {
                prSt.setFloat(12, chargeLocation.getTotalCharges());
            }
            if (chargeLocation.getResteACharge() == null) {
                prSt.setNull(13, java.sql.Types.FLOAT);
            } else {
                prSt.setFloat(13, chargeLocation.getResteACharge());
            }
            if (chargeLocation.getNouvelleProvision() == null) {
                prSt.setNull(14, java.sql.Types.FLOAT);
            } else {
                prSt.setFloat(14, chargeLocation.getNouvelleProvision());
            }
            if (chargeLocation.getCLActifON()) prSt.setString(15, "O");
            else prSt.setString(15, "N");
            prSt.setString(16, chargeLocation.getChargeBatiment().getIDChargeBatiment());
            prSt.setString(17, chargeLocation.getBail().getIDContrat());
            prSt.setString(18, chargeLocation.getIDChargeLocation());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
