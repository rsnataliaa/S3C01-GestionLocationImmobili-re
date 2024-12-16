package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.Requete;
import modele.dao.requetes.RequeteSelectLocation;

public class DaoLocation extends DaoModele<Location> implements Dao<Location> {

    @Override
    public List<Location> findAll() throws SQLException {
        return find(new RequeteSelectLocation());
    }

    @Override
    public void update(Location obj) throws SQLException {
        miseAJour(new RequeteSelectLocation(), obj);
    }

    @Override
    public void create(Location obj) {
    }

    @Override
    public void delete(Location obj) throws SQLException {
    }

    @Override
    protected Location creerInstance(ResultSet curseur) throws SQLException {
        // à completer
        return null;
    }
}
