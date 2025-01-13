package modele.dao.requetes;

import modele.Garage;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteDeleteGarageByID extends Requete<modele.Garage> {
    @Override
    public String requete() {
        return "DELETE FROM SAE_Garage WHERE IDBien = ?";
    }

    @Override
    public void parametres(PreparedStatement prSt, Garage garage) {
        if (garage == null) {
            throw new IllegalArgumentException("Un identifiant est nécessaire pour exécuter la requête.");
        }
        try {
            prSt.setString(1, garage.getIDBien());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
