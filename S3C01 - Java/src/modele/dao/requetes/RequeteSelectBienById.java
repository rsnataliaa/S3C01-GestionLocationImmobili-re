package modele.dao.requetes;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import modele.Bien;

public class RequeteSelectBienById extends Requete<Bien> {

    @Override
    public String requete() {
        // Requête SQL pour trouver un groupe par ID
        return "SELECT * FROM Bien WHERE ID = ?";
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
