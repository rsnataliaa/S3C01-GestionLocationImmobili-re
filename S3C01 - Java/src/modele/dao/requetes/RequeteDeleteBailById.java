package modele.dao.requetes;

import modele.Bail;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteDeleteBailById extends Requete<Bail> {
    @Override
    public String requete() {
        return "DELETE FROM SAE_BAIL WHERE IDContrat = ?";
    }

    @Override
    public void parametres(PreparedStatement prSt, Bail bail) {
        if (bail == null) {
            throw new IllegalArgumentException("L'assurance ne peux être vide");
        }
        try {
            prSt.setString(1, bail.getIDContrat());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
