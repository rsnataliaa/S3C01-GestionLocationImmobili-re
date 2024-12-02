package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.Requete;
import modele.dao.requetes.RequeteSelectChargeBatiment;

public class DaoChargeBatiment extends DaoModele<ChargeBatiment> implements Dao<ChargeBatiment> {

    @Override
    public List<ChargeBatiment> findAll() throws SQLException {
return find(new RequeteSelectChargeBatiment());
    }

@Override
public void update(ChargeBatiment obj) throws SQLException {
miseAJour(new RequeteSelectChargeBatiment(), obj);
}

@Override
    public void create(ChargeBatiment obj) {
    }

    @Override
    public void delete(ChargeBatiment obj) throws SQLException {
    }

    @Override
    protected ChargeBatiment creerInstance(ResultSet curseur) throws SQLException {
		// à completer
        return null;
    }
}
