package modele.dao.requetes;

import modele.ChargeBatiment;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteCreateChargeBatiment extends Requete<ChargeBatiment> {

    @Override
    public String requete() {
        return "INSERT INTO SAE_ChargeBatiment (IDChargeBatiment, AnneeCharge, FrequenceChargeElec, TotalDesCotisations_TF, " +
                "   OrdureMenagere, Pourcentage, FrequenceChargeEau, CBActifON, IDBatiment) " +
                "   VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
    }

    @Override
    public void parametres(PreparedStatement prSt, ChargeBatiment chargeBatiment) {
        if (chargeBatiment == null) {
            throw new IllegalArgumentException("La chargeBatiment ne peux être vide");
        }
        try {
            prSt.setString(1, chargeBatiment.getIDChargeBatiment());
            prSt.setString(2, chargeBatiment.getAnneeCharge());
            prSt.setInt(3, chargeBatiment.getFrequenceChargeElec());
            prSt.setInt(4, chargeBatiment.getTotalCotisationTaxeFonciere());
            prSt.setFloat(5, chargeBatiment.getMontantOrdureMenagere());
            prSt.setFloat(6, chargeBatiment.getPourcentage());
            prSt.setInt(7, chargeBatiment.getFrequenceChargeEau());
            if (chargeBatiment.getCBActifON()) {
                prSt.setString(8, "O");
            } else {
                prSt.setString(8, "N");
            }
            prSt.setString(9, chargeBatiment.getBatiment().getIDBatiment());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
