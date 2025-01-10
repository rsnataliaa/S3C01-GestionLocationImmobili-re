package modele.dao.requetes;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteDeleteGarageByID extends Requete<modele.Garage> {
    @Override
    public String requete() {
        return "DELETE FROM SAE_Garage WHERE IDBien = ?";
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
