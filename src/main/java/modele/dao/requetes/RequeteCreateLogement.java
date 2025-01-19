package modele.dao.requetes;

import modele.Logement;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteCreateLogement extends Requete<modele.Logement> {
    @Override
    public String requete() {
        return "INSERT INTO SAE_Logement (NbDePiece, Equipements ,IDBien)" +
                "VALUES (?, ?, ?)";
    }

    @Override
    public void parametres(PreparedStatement prSt, Logement logement) {
        if (logement == null) {
            throw new IllegalArgumentException("Le logement ne peux être vide");
        }
        try {
            prSt.setInt(1, logement.getNbPiece());
            prSt.setString(2, logement.getStringEquipements());
            prSt.setString(3, logement.getIDBien());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
