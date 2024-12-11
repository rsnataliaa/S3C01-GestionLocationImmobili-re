package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.Requete;
import modele.dao.requetes.RequeteSelectLocataire;

public class DaoLocataire extends DaoModele<Locataire> implements Dao<Locataire> {

    @Override
    public List<Locataire> findAll() throws SQLException {
return find(new RequeteSelectLocataire());
    }

@Override
public void update(Locataire obj) throws SQLException {
miseAJour(new RequeteSelectLocataire(), obj);
}

@Override
    public void create(Locataire obj) {
    }

    @Override
    public void delete(Locataire obj) throws SQLException {
    }

    @Override
    protected Locataire creerInstance(ResultSet curseur) throws SQLException {
		// à completer
        return null;
    }
}
