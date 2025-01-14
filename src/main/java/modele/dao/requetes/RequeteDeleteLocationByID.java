package modele.dao.requetes;

import modele.Location;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteDeleteLocationByID extends Requete<modele.Location> {
    @Override
    public String requete() {
        return "DELETE FROM SAE_Location WHERE IDContrat = ?";
    }

    @Override
    public void parametres(PreparedStatement prSt, Location loc) {
        if (loc == null) {
            throw new IllegalArgumentException("Un identifiant est nécessaire pour exécuter la requête.");
        }
        try {
            prSt.setString(1, loc.getIDContrat());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
