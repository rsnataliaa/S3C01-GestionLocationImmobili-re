package modele.dao.requetes;

import modele.Devis;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteDeleteDevisById extends Requete<Devis> {

    @Override
    public String requete() {
        return "DELETE FROM SAE_Devis WHERE NumDevis = ?";
    }

    @Override
    public void parametres(PreparedStatement prSt, Devis devis) {
        if (devis == null) {
            throw new IllegalArgumentException("Le devis ne peux être vide");
        }
        try {
            prSt.setString(1, devis.getNumDevis());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
