package modele.dao.requetes;

import modele.ChargeBatiment;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteCreateChargeBatiment extends Requete<ChargeBatiment> {

    @Override
    public String requete() {
        return "INSERT INTO SAE_ChargeBatiment (IDChargeBatiment, AnneeCharge, FrequenceChargeElec, TotalDesCotisations_TF, " +
                "   OrdureMenagere, Pourcentage, FrequenceChargeEau, StatutRegularisationBatiment, IDBatiment) " +
                "   VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
    }

    @Override
    public void parametres(PreparedStatement prSt, ChargeBatiment chargeBatiment) {
        if (chargeBatiment == null) {
            throw new IllegalArgumentException("Le bâtiment ne peux être vide");
        }
        try {
            prSt.setString(1, chargeBatiment.getIDChargeBatiment());
            prSt.setString(2, chargeBatiment.getAnneeCharge());
            prSt.setString(3, chargeBatiment.getFrequenceChargeElec());
            prSt.setString(4, String.valueOf(chargeBatiment.getTotalCotisationTaxeFonciere()));
            prSt.setString(5, String.valueOf(chargeBatiment.getMontantOrdureMenagere()));
            prSt.setString(6, String.valueOf(chargeBatiment.getPourcentage()));
            prSt.setString(7, chargeBatiment.getFrequenceChargeEau());
            prSt.setString(8, chargeBatiment.getStatutRegularisationBatiment());
            prSt.setString(9, chargeBatiment.getBatiment().getIDBatiment());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
