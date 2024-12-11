package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.Requete;
import modele.dao.requetes.RequeteSelectGarage;

public class DaoGarage extends DaoModele<Garage> implements Dao<Garage> {

    @Override
    public List<Garage> findAll() throws SQLException {
return find(new RequeteSelectGarage());
    }

@Override
public void update(Garage obj) throws SQLException {
miseAJour(new RequeteSelectGarage(), obj);
}

@Override
    public void create(Garage obj) {
    }

    @Override
    public void delete(Garage obj) throws SQLException {
    }

    @Override
    protected Garage creerInstance(ResultSet curseur) throws SQLException {
		// à completer
        return null;
    }
}
