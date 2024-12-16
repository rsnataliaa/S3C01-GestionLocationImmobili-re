package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.Requete;
import modele.dao.requetes.RequeteSelectAssurance;

public class DaoAssurance extends DaoModele<Assurance> implements Dao<Assurance> {

    @Override
    public List<Assurance> findAll() throws SQLException {
        return find(new RequeteSelectAssurance());
    }

    @Override
    public void update(Assurance obj) throws SQLException {
        miseAJour(new RequeteSelectAssurance(), obj);
    }

    @Override
    public void create(Assurance obj) {
    }

    @Override
    public void delete(Assurance obj) throws SQLException {
    }

    @Override
    protected Assurance creerInstance(ResultSet curseur) throws SQLException {
        // à completer
        return null;
    }
}
