package modele.dao.requetes;

import modele.ChargeBatiment;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteDeleteChargeBatimentById extends Requete<ChargeBatiment> {

    @Override
    public String requete() {
        return "DELETE FROM SAE_ChargeBatiment WHERE IDChargeBatiment = ?";
    }

    @Override
    public void parametres(PreparedStatement prSt, ChargeBatiment chargeBatiment) {
        if (chargeBatiment == null) {
            throw new IllegalArgumentException("La ChargeBatiment ne peux être vide");
        }
        try {
            prSt.setString(1, chargeBatiment.getIDChargeBatiment());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
