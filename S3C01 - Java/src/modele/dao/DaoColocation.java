package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.Requete;
import modele.dao.requetes.RequeteSelectColocation;

public class DaoColocation extends DaoModele<Colocation> implements Dao<Colocation> {

    @Override
    public List<Colocation> findAll() throws SQLException {
return find(new RequeteSelectColocation());
    }

@Override
public void update(Colocation obj) throws SQLException {
miseAJour(new RequeteSelectColocation(), obj);
}

@Override
    public void create(Colocation obj) {
    }

    @Override
    public void delete(Colocation obj) throws SQLException {
    }

    @Override
    protected Colocation creerInstance(ResultSet curseur) throws SQLException {
		// à completer
        return null;
    }
}
