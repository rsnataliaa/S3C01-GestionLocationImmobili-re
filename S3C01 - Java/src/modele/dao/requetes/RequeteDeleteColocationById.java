package modele.dao.requetes;

import modele.Colocation;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteDeleteColocationById extends Requete<Colocation> {

    @Override
    public String requete() {
        return "DELETE FROM SAE_Colocation WHERE IDContrat = ?";
    }

    @Override
    public void parametres(PreparedStatement prSt, Colocation colocation) {
        if (colocation == null) {
            throw new IllegalArgumentException("Le colocation ne peux être vide");
        }
        try {
            prSt.setString(1, colocation.getIDContrat());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
