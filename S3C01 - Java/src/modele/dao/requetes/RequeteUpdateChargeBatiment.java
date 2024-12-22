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
            prSt.setString(3, String.valueOf(chargeBatiment.getMontantElectricite()));
            prSt.setString(4, String.valueOf(chargeBatiment.getTotalCotisationTaxeFonciere()));
            prSt.setString(5, String.valueOf(chargeBatiment.getMontantOrdureMenagere()));
            prSt.setString(6, String.valueOf(chargeBatiment.getMontantADeclarer()));
            prSt.setString(7, String.valueOf(chargeBatiment.getPourcentage()));
            prSt.setString(8, String.valueOf(chargeBatiment.getEauTotalFacture()));
            prSt.setString(9, String.valueOf(chargeBatiment.getEauMontantBaseCompteur()));
            prSt.setString(10, String.valueOf(chargeBatiment.getEauPrixMoyenConsommation()));
            prSt.setString(11, chargeBatiment.getStatutRegularisationBatiment());
            prSt.setString(12, chargeBatiment.getIDChargeBatiment());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
