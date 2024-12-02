package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.Requete;
import modele.dao.requetes.RequeteSelectChargeLocation;

public class DaoChargeLocation extends DaoModele<ChargeLocation> implements Dao<ChargeLocation> {

    @Override
    public List<ChargeLocation> findAll() throws SQLException {
return find(new RequeteSelectChargeLocation());
    }

@Override
public void update(ChargeLocation obj) throws SQLException {
miseAJour(new RequeteSelectChargeLocation(), obj);
}

@Override
    public void create(ChargeLocation obj) {
    }

    @Override
    public void delete(ChargeLocation obj) throws SQLException {
    }

    @Override
    protected ChargeLocation creerInstance(ResultSet curseur) throws SQLException {
		// à completer
        return null;
    }
}
