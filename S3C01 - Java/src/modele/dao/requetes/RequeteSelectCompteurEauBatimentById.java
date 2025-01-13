package modele.dao.requetes;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import modele.CompteurEauBatiment;

public class RequeteSelectCompteurEauBatimentById extends Requete<CompteurEauBatiment> {

    @Override
    public String requete() {
        // Requête SQL pour trouver un groupe par ID
        return "SELECT * FROM SAE_CompteurEauBatiment WHERE NumCompteur = ?";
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
