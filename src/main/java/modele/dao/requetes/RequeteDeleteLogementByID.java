package modele.dao.requetes;

import modele.Logement;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteDeleteLogementByID extends Requete<modele.Logement> {
    @Override
    public String requete() {
        return "DELETE FROM SAE_Logement WHERE IDBien = ?";
    }

    @Override
    public void parametres(PreparedStatement prSt, Logement logement) {
        if (logement == null) {
            throw new IllegalArgumentException("Un identifiant est nécessaire pour exécuter la requête.");
        }
        try {
            prSt.setString(1, logement.getIDBien());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
