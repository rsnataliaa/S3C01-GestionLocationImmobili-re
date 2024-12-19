package modele.dao.requetes;

import modele.Assurance;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteDeleteAssuranceById extends Requete<Assurance> {

    @Override
    public String requete() {
        return "DELETE FROM SAE_ASSURANCE WHERE numContrat = ?";
    }

    @Override
    public void parametres(PreparedStatement prSt, Assurance assurance) {
        if (assurance == null) {
            throw new IllegalArgumentException("L'assurance ne peux être vide");
        }
        try {
            prSt.setString(1, assurance.getNumContrat());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
