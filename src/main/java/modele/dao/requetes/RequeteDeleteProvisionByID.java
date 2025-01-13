package modele.dao.requetes;

import modele.Provision;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteDeleteProvisionByID extends Requete<modele.Provision> {
    @Override
    public String requete() {
        return "DELETE FROM SAE_Provision WHERE IDProvision = ?";
    }

    @Override
    public void parametres(PreparedStatement prSt, Provision provision) {
        if (provision == null) {
            throw new IllegalArgumentException("Un identifiant est nécessaire pour exécuter la requête.");
        }
        try {
            prSt.setString(1, provision.getIDProvision());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
