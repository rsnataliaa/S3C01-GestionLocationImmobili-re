package modele.dao.requetes;

import modele.Batiment;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteCreateBatiment extends Requete<Batiment> {

    @Override
    public String requete() {
        return "INSERT INTO SAE_Batiment (IDBatiment, Adresse, CP, Ville, DateConstruction, BatActifON) " +
                "VALUES (?, ?, ?, ?, ?, ?)";
    }

    @Override
    public void parametres(PreparedStatement prSt, Batiment batiment) {
        if (batiment == null) {
            throw new IllegalArgumentException("Le bâtiment ne peux être vide");
        }
        try {
            prSt.setString(1, batiment.getIDBatiment());
            prSt.setString(2, batiment.getAdresse());
            prSt.setString(3, batiment.getCodePostal());
            prSt.setString(4, batiment.getVille());
            prSt.setDate(5, java.sql.Date.valueOf(batiment.getDateConstruction()));
            if (batiment.getBatActifON()) {
                prSt.setString(6, "O");
            } else {
                prSt.setString(6, "N");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
