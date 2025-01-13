package modele.dao.requetes;

import modele.ChargeBatiment;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;

public class RequeteUpdateChargeBatiment extends Requete<ChargeBatiment> {

    @Override
    public String requete() {
        return "UPDATE SAE_ChargeBatiment\n" +
                "SET \n" +
                "    AnneeCharge = ?, FrequenceChargeElec = ?, TotalDesCotisations_TF = ?, \n" +
                "    OrdureMenagere = ?, Pourcentage = ?, FrequenceChargeEau = ?, \n" +
                "    CBActifON = ?, IDBatiment = ?\n" +
                "WHERE IDChargeBatiment = ?\n";
    }

    @Override
    public void parametres(PreparedStatement prSt, ChargeBatiment chargeBatiment) {
        if (chargeBatiment == null) {
            throw new IllegalArgumentException("Le Charge Batiment ne peux être vide");
        }
        try {
            prSt.setString(1, chargeBatiment.getAnneeCharge());
            prSt.setInt(2, chargeBatiment.getFrequenceChargeElec());
            prSt.setInt(3, chargeBatiment.getTotalCotisationTaxeFonciere());
            prSt.setFloat(4, chargeBatiment.getMontantOrdureMenagere());
            prSt.setFloat(5, chargeBatiment.getPourcentage());
            prSt.setInt(6, chargeBatiment.getFrequenceChargeEau());
            if (chargeBatiment.getCBActifON()) prSt.setString(7, "O");
            else prSt.setString(7, "N");
            prSt.setString(8, chargeBatiment.getBatiment().getIDBatiment());
            prSt.setString(9, chargeBatiment.getIDChargeBatiment());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
