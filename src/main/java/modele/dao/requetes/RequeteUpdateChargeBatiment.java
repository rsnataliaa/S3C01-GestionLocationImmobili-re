package modele.dao.requetes;

import modele.ChargeBatiment;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;

public class RequeteUpdateChargeBatiment extends Requete<ChargeBatiment> {

    @Override
    public String requete() {
        return "UPDATE SAE_ChargeBatiment SET AnneeCharge = ?, FrequenceChargeElec = ?, electricite = ?, " +
                "   TotalDesCotisations_TF = ?, OrdureMenagere = ?, aDeclarer = ?, Pourcentage = ?, entretien = ?, " +
                "   FrequenceChargeEau = ?, eauConsommation = ?, eauTotalFacture = ?, eauCompteur = ?, " +
                "   eauPrixMoyenConso = ?, CBActifON = ?, IDBatiment = ? " +
                "WHERE IDChargeBatiment = ?";
    }

    @Override
    public void parametres(PreparedStatement prSt, ChargeBatiment chargeBatiment) {
        if (chargeBatiment == null) {
            throw new IllegalArgumentException("Le Charge Batiment ne peux Ãªtre vide");
        }
        try {
            prSt.setString(1, chargeBatiment.getAnneeCharge());
            prSt.setInt(2, chargeBatiment.getFrequenceChargeElec());
            if (chargeBatiment.getMontantElectricite() == null) {
                prSt.setNull(3, Types.FLOAT);
            } else {
                prSt.setFloat(3, chargeBatiment.getMontantElectricite());
            }
            prSt.setInt(4, chargeBatiment.getTotalCotisationTaxeFonciere());
            prSt.setFloat(5, chargeBatiment.getMontantOrdureMenagere());
            if (chargeBatiment.getMontantADeclarer() == null) {
                prSt.setNull(6, Types.FLOAT);
            } else {
                prSt.setFloat(6, chargeBatiment.getMontantADeclarer());
            }
            prSt.setFloat(7, chargeBatiment.getPourcentage());
            if (chargeBatiment.getMontantEntretien() == null) {
                prSt.setNull(8, Types.FLOAT);
            } else {
                prSt.setFloat(8, chargeBatiment.getMontantEntretien());
            }
            prSt.setInt(9, chargeBatiment.getFrequenceChargeEau());
            if (chargeBatiment.getEauConsommation() == null) {
                prSt.setNull(10, Types.FLOAT);
            } else {
                prSt.setFloat(10, chargeBatiment.getEauConsommation());
            }
            if (chargeBatiment.getEauTotalFacture() == null) {
                prSt.setNull(11, Types.FLOAT);
            } else {
                prSt.setFloat(11, chargeBatiment.getEauTotalFacture());
            }
            if (chargeBatiment.getEauConsommation() == null) {
                prSt.setNull(12, Types.FLOAT);
            } else {
                prSt.setFloat(12, chargeBatiment.getEauConsommation());
            }
            if (chargeBatiment.getEauPrixMoyenConsommation() == null) {
                prSt.setNull(13, Types.FLOAT);
            } else {
                prSt.setFloat(13, chargeBatiment.getEauPrixMoyenConsommation());
            }
            if (chargeBatiment.getCBActifON()) {
                prSt.setString(14, "O");
            } else {
                prSt.setString(14, "N");
            }
            prSt.setString(15, chargeBatiment.getBatiment().getIDBatiment());
            prSt.setString(16, chargeBatiment.getIDChargeBatiment());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
