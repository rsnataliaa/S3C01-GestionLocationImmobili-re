package modele.dao.requetes;

import modele.Garage;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteCreateGarage extends Requete<modele.Garage> {
    @Override
    public String requete() {
        return "INSERT INTO SAE_Garage (IDBien, Acces) VALUES (?,?)";
    }

    @Override
    public void parametres(PreparedStatement prSt, Garage garage) {
        if (garage == null) {
            throw new IllegalArgumentException("Le garage ne peux être vide");
        }
        try {
            prSt.setString(1, garage.getIDBien());
            prSt.setString(2, garage.getAcces());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
