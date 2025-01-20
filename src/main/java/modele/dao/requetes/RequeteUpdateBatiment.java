package modele.dao.requetes;

import modele.Batiment;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteUpdateBatiment extends Requete<Batiment> {

    @Override
    public String requete() {
        return "UPDATE SAE_Batiment SET Adresse = ?, CP = ?, Ville = ?, DateConstruction = ?, BatActifON = ? " +
                "WHERE IDBatiment = ?";
    }

    @Override
    public void parametres(PreparedStatement prSt, Batiment batiment) {
        if (batiment == null) {
            throw new IllegalArgumentException("Le bâtiment ne peux être vide");
        }
        try {
            prSt.setString(1, batiment.getAdresse());
            prSt.setString(2, batiment.getCodePostal());
            prSt.setString(3, batiment.getVille());
            prSt.setDate(4, java.sql.Date.valueOf(batiment.getDateConstruction()));
            if (batiment.getBatActifON()) {
                prSt.setString(5, "O");
            } else {
                prSt.setString(5, "N");
            }
            prSt.setString(6, batiment.getIDBatiment());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
