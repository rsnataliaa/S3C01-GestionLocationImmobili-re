package modele.dao.requetes;

import modele.Bien;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteDeleteBienById extends Requete<Bien> {

    @Override
    public String requete() {
        return "DELETE FROM SAE_Bien WHERE IDBien = ?";
    }

    @Override
    public void parametres(PreparedStatement prSt, Bien bien) {
        if (bien == null) {
            throw new IllegalArgumentException("Le bien ne peux être vide");
        }
        try {
            prSt.setString(1, bien.getIDBien());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
