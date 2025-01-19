package modele.dao.requetes;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import modele.ChargeLocation;

public class RequeteSelectChargeLocationByIdBail extends Requete<ChargeLocation> {

    public String requete() {
        return "SELECT * FROM SAE_ChargeLocation WHERE IDContrat = ?" +
                "   ORDER BY IDChargeLocation DESC FETCH FIRST 1 ROWS ONLY";
    }

    @Override
    public void parametres(PreparedStatement prSt, String... id) {
        if (id.length < 1) {
            throw new IllegalArgumentException("Un identifiant est nécessaire pour exécuter la requête.");
        }
        try {
            prSt.setString(1, id[0]);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
