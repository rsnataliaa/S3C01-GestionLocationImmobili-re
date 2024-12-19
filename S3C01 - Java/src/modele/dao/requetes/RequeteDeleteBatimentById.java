package modele.dao.requetes;

import modele.Batiment;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteDeleteBatimentById extends Requete<Batiment> {

    @Override
    public String requete() {
        return "DELETE FROM SAE_Batiment WHERE IDBatiment = ?)";
    }

    @Override
    public void parametres(PreparedStatement prSt, Batiment batiment) {
        if (batiment == null) {
            throw new IllegalArgumentException("L'assurance ne peux être vide");
        }
        try {
            prSt.setString(1, batiment.getIDBatiment());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
