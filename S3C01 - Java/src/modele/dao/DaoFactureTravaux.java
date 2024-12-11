package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.Requete;
import modele.dao.requetes.RequeteSelectFactureTravaux;

public class DaoFactureTravaux extends DaoModele<FactureTravaux> implements Dao<FactureTravaux> {

    @Override
    public List<FactureTravaux> findAll() throws SQLException {
return find(new RequeteSelectFactureTravaux());
    }

@Override
public void update(FactureTravaux obj) throws SQLException {
miseAJour(new RequeteSelectFactureTravaux(), obj);
}

@Override
    public void create(FactureTravaux obj) {
    }

    @Override
    public void delete(FactureTravaux obj) throws SQLException {
    }

    @Override
    protected FactureTravaux creerInstance(ResultSet curseur) throws SQLException {
		// à completer
        return null;
    }
}
