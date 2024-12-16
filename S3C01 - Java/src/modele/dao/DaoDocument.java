package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.Requete;
import modele.dao.requetes.RequeteSelectBail;
import modele.dao.requetes.RequeteSelectDocument;

public class DaoDocument extends DaoModele<Document> implements Dao<Document> {

    @Override
    public List<Document> findAll() throws SQLException {
        return find(new RequeteSelectDocument());
    }

    @Override
    public void update(Document obj) throws SQLException {
        miseAJour(new RequeteSelectDocument(), obj);
    }

    @Override
    public void create(Document obj) {
    }

    @Override
    public void delete(Document obj) throws SQLException {
    }

    @Override
    protected Document creerInstance(ResultSet curseur) throws SQLException {
        if (curseur.next()) {
            Bail bail = new DaoBail().findById(new RequeteSelectBail(), curseur.getString("IDContrat"));
            String IDDocument = curseur.getString("IDDocument");
            String NomDocument = curseur.getString("NomDocument");
            String TypeDocument = curseur.getString("TypeDocument");
            String LienDocument = curseur.getString("LienDocument");
            return new Document(IDDocument, NomDocument, TypeDocument, LienDocument, bail);

        } else {
            throw new SQLException("Aucune donnée trouvé pour ce bail");
        }
    }
}
