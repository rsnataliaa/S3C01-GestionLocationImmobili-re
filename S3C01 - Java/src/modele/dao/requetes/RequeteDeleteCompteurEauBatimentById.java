package modele.dao.requetes;

import modele.CompteurEauBatiment;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteDeleteCompteurEauBatimentById extends Requete<CompteurEauBatiment> {

    @Override
    public String requete() {
        return "DELETE FROM SAE_CompteurEauBatiment WHERE NumCompteur = ?";
    }

    @Override
    public void parametres(PreparedStatement prSt, CompteurEauBatiment compteur) {
        if (compteur == null) {
            throw new IllegalArgumentException("Le compteur ne peux être vide");
        }
        try {
            prSt.setString(1, compteur.getNumCompteur());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
