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
    public void parametres(PreparedStatement prSt, Location location) {
        if (location == null) {
            throw new IllegalArgumentException("La location ne peux être vide");
        }
        try {
            prSt.setString(1, location.getIDContrat());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
