package modele.dao.requetes;

import modele.Assurance;
import modele.Garage;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteUpdateGarage extends Requete<modele.Garage> {
    @Override
    public String requete() {
        return "UPDATE SAE_Garage SET Acces = ? WHERE IDBien = ?";
    }

    @Override
    public void parametres(PreparedStatement prSt, Garage garage) {
        if (garage == null) {
            throw new IllegalArgumentException("Le garage ne peux être vide");
        }
        try {
            prSt.setString(1, garage.getAcces());
            prSt.setString(2, garage.getIDBien());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
