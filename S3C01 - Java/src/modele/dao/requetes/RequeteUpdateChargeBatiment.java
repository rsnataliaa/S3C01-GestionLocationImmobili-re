package modele.dao.requetes;

import modele.ChargeBatiment;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteUpdateChargeBatiment extends Requete<ChargeBatiment> {

    @Override
    public String requete() {
        return "UPDATE SAE_ChargeBatiment SET AnneeCharge = ? AND FrequenceChargeElec = ? AND " +
                "   electricite = ? AND TotalDesCotisations_TF = ? AND OrdureMenagere = ? AND aDeclarer = ? AND " +
                "   Pourcentage = ? AND entretien = ? AND FrequenceChargeEau = ? AND eauConsommation = ? AND " +
                "   eauTotalFacture = ? AND eauCompteur = ? AND eauPrixMoyenConso = ? AND " +
                "   StatutRegularisationBatiment = ? AND IDBatiment = ? " +
                "   WHERE IDChargeBatiment = ?";
    }

    @Override
    public void parametres(PreparedStatement prSt, ChargeBatiment chargeBatiment) {
        if (chargeBatiment == null) {
            throw new IllegalArgumentException("Le bien ne peux être vide");
        }
        try {
            prSt.setString(1, chargeBatiment.getAnneeCharge());
            prSt.setString(2, chargeBatiment.getFrequenceChargeElec());
            prSt.setFloat(3, chargeBatiment.getMontantElectricite());
            prSt.setInt(4, chargeBatiment.getTotalCotisationTaxeFonciere());
            prSt.setFloat(5, chargeBatiment.getMontantOrdureMenagere());
            prSt.setFloat(6, chargeBatiment.getMontantADeclarer());
            prSt.setFloat(7, chargeBatiment.getPourcentage());
            prSt.setFloat(8, chargeBatiment.getMontantEntretien());
            prSt.setString(9, chargeBatiment.getFrequenceChargeEau());
            prSt.setInt(10, chargeBatiment.getEauConsommation());
            prSt.setFloat(11, chargeBatiment.getEauTotalFacture());
            prSt.setFloat(12, chargeBatiment.getEauMontantBaseCompteur());
            prSt.setFloat(13, chargeBatiment.getEauPrixMoyenConsommation());
            prSt.setString(14, chargeBatiment.getStatutRegularisationBatiment());
            prSt.setString(15, chargeBatiment.getIDChargeBatiment());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
