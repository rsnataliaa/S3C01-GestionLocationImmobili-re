package modele.dao.requetes;

import modele.Document;
import modele.Location;
import java.io.FileInputStream;

import java.io.FileNotFoundException;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteCreateDocument extends Requete<modele.Document> {
    @Override
    public String requete() {
        return "INSERT INTO SAE_Document (IDDocument, NomDocument, TypeDocument, FileData, DateAjout, IDContrat, ArchiverON) " +
                "VALUES (?, ?, ?, ?, ?, ?)";
    }

    @Override
    public void parametres(PreparedStatement prSt, Document document) {
        if (document == null) {
            throw new IllegalArgumentException("La document ne peux être vide");
        }
        try {
            prSt.setString(1, document.getIDDocument());
            prSt.setString(2, document.getNomDocument());
            prSt.setString(3, document.getTypeDocument());
            prSt.setBlob(4, new FileInputStream(document.getFichier()));
            prSt.setDate(5, Date.valueOf(document.getDateAjout()));
            prSt.setString(6, document.getBail().getIDContrat());
            if (document.getArchiverON()) prSt.setString(7, "O");
            else prSt.setString(7, "N");
        }  catch (SQLException | FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}
