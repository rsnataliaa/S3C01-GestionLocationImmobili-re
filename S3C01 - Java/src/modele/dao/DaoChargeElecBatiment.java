package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.Requete;
import modele.dao.requetes.RequeteSelectChargeElecBatiment;

public class DaoChargeElecBatiment extends DaoModele<ChargeElecBatiment> implements Dao<ChargeElecBatiment> {

    @Override
    public List<ChargeElecBatiment> findAll() throws SQLException {
return find(new RequeteSelectChargeElecBatiment());
    }

@Override
public void update(ChargeElecBatiment obj) throws SQLException {
miseAJour(new RequeteSelectChargeElecBatiment(), obj);
}

@Override
    public void create(ChargeElecBatiment obj) {
    }

    @Override
    public void delete(ChargeElecBatiment obj) throws SQLException {
    }

    @Override
    protected ChargeElecBatiment creerInstance(ResultSet curseur) throws SQLException {
		// à completer
        return null;
    }
}
