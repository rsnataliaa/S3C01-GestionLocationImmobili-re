package modele.dao.requetes;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import modele.ChargeBatiment;

public class RequeteSelectChargeBatimentById extends Requete<ChargeBatiment> {

    @Override
    public String requete() {
        // Requête SQL pour trouver un groupe par ID
        return "SELECT * FROM ChargeBatiment WHERE ID = ?";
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
