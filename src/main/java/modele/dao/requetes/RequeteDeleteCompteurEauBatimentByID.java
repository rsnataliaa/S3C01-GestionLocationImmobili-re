package modele.dao.requetes;

import modele.CompteurEauBatiment;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteDeleteCompteurEauBatimentByID extends Requete<modele.CompteurEauBatiment> {
    @Override
    public String requete() {
        // Requête SQL pour trouver un groupe par ID
        return "DELETE FROM SAE_CompteurEauBatiment WHERE NumCompteur = ?";
    }

    @Override
    public void parametres(PreparedStatement prSt, CompteurEauBatiment compteurEauBatiment) {
        if (compteurEauBatiment == null) {
            throw new IllegalArgumentException("Un identifiant est nécessaire pour exécuter la requête.");
        }
        try {
            prSt.setString(1, compteurEauBatiment.getNumCompteur());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
