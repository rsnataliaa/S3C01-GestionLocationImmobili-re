package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.*;

import javax.print.Doc;

public class DaoDocument extends DaoModele<Document> implements Dao<Document> {

    @Override
    public List<Document> findAll() throws SQLException {
        return find(new RequeteSelectDocument());
    }

    @Override
    public void update(Document obj) throws SQLException {
        Document doc = new DaoDocument().findById(new RequeteSelectDocumentById(), obj.getIDDocument());
        if (doc != null) {
            try {
                miseAJour(new RequeteUpdateDocument(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La document existe déjà dans la BD");
        }
    }

    @Override
    public void create(Document obj) throws SQLException {
        Document doc = new DaoDocument().findById(new RequeteSelectDocumentById(), obj.getIDDocument());
        if (doc == null) {
            try {
                miseAJour(new RequeteCreateDocument(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La document existe déjà dans la BD");
        }
    }

    @Override
    public void delete(Document obj) throws SQLException {
        Document doc = new DaoDocument().findById(new RequeteSelectDocumentById(), obj.getIDDocument());
        if (doc != null) {
            try {
                miseAJour(new RequeteDeleteDocumentByID(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La protection juridique existe déjà dans la BD");
        }
    }

    @Override
    protected Document creerInstance(ResultSet curseur) throws SQLException {
        try {
            Bail bail = new DaoBail().findById(new RequeteSelectBail(), curseur.getString("IDContrat"));
            String IDDocument = curseur.getString("IDDocument");
            String NomDocument = curseur.getString("NomDocument");
            String TypeDocument = curseur.getString("TypeDocument");
            String LienDocument = curseur.getString("LienDocument");
            String dateAjout = curseur.getString("dateAjout");
            Document doc = new Document(IDDocument, NomDocument, TypeDocument, LienDocument, dateAjout, bail);
            doc.setArchiverON(curseur.getString("ArchiverON").equals("O"));
            return doc;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
