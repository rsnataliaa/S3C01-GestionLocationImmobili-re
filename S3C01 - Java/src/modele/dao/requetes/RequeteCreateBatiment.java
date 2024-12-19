package modele.dao.requetes;

import modele.Bail;
import modele.Batiment;

import javax.swing.plaf.basic.BasicMenuItemUI;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteCreateBatiment extends Requete<Batiment> {

    @Override
    public String requete() {
        return "INSERT INTO SAE_Batiment (IDBatiment, Adresse, CP, Ville, DateConstruction) " +
                "VALUES (?, ?, ?, ?, ?)";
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
            prSt.setString(5, batiment.getDateConstruction());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
