package modele.dao.requetes;

import modele.Locataire;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteDeleteLocataireByID extends Requete<Locataire>{
    @Override
    public String requete() {
        return "DELETE FROM SAE_Locataire WHERE IDLocataire = ?";
    }

    @Override
    public void parametres(PreparedStatement prSt, Locataire loc) {
        if (loc == null) {
            throw new IllegalArgumentException("Le locataire ne peux être vide");
        }
        try {
            prSt.setString(1, loc.getIDLocataire());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
