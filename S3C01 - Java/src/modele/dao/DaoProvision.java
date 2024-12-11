package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.Requete;
import modele.dao.requetes.RequeteSelectProvision;

public class DaoProvision extends DaoModele<Provision> implements Dao<Provision> {

    @Override
    public List<Provision> findAll() throws SQLException {
return find(new RequeteSelectProvision());
    }

@Override
public void update(Provision obj) throws SQLException {
miseAJour(new RequeteSelectProvision(), obj);
}

@Override
    public void create(Provision obj) {
    }

    @Override
    public void delete(Provision obj) throws SQLException {
    }

    @Override
    protected Provision creerInstance(ResultSet curseur) throws SQLException {
		// à completer
        return null;
    }
}
