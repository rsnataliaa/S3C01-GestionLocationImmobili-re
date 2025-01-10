package modele.dao.requetes;

import modele.Locataire;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteDeleteLocataireByID extends Requete<Locataire>{
    @Override
    public String requete() {
        return "DELETE FROM SAE_Locataire WHERE IDLocataire = ?";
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
