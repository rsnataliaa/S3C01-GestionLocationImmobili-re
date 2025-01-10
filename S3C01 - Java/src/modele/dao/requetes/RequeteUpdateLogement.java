package modele.dao.requetes;

import modele.Assurance;
import modele.Logement;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteUpdateLogement extends Requete<modele.Logement> {
    @Override
    public String requete() {
        return "UPDATE SAE_Logement SET NbDePieces = ?, Equipements = ? WHERE IDBien = ?";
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
