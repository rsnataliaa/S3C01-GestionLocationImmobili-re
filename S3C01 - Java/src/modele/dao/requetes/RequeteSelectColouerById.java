package modele.dao.requetes;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import modele.Colouer;

public class RequeteSelectColouerById extends Requete<Colouer> {

    @Override
    public String requete() {
        // TODO à revoir
        return "SELECT * FROM SAE_Colouer WHERE IDContrat = ? AND IDLocataire = ?";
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
