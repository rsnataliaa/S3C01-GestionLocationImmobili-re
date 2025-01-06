package modele.dao.requetes;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import modele.Document;

public class RequeteSelectDocumentById extends Requete<Document> {

    @Override
    public String requete() {
        return "SELECT * FROM SAE_Document WHERE IDDocument = ?";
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
