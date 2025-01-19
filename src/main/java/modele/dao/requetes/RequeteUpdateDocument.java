package modele.dao.requetes;

import modele.Document;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteUpdateDocument extends Requete<modele.Document> {
    @Override
    public String requete() {
        return "UPDATE SAE_Document SET NomDocument= ?, TypeDocument= ?, FileData= ?, DateAjout= ?,ArchiverON = ?, IDContrat = ? " +
                "WHERE IDDocument = ?";
    }

    @Override
    public void parametres(PreparedStatement prSt, Document document) {
        if (document == null) {
            throw new IllegalArgumentException("La document ne peux être vide");
        }
        try {
            prSt.setString(1, document.getNomDocument());
            prSt.setString(2, document.getTypeDocument());
            prSt.setBlob(3, new FileInputStream(document.getFichier()));
            prSt.setDate(4, Date.valueOf(document.getDateAjout()));
            if (document.getArchiverON()) prSt.setString(5, "O");
            else prSt.setString(5, "N");
            prSt.setString(6, document.getBail().getIDContrat());
            prSt.setString(7, document.getIDDocument());
        }  catch (SQLException | FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}
