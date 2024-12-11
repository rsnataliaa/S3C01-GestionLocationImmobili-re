package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.Requete;
import modele.dao.requetes.RequeteSelectCompteurEauBatiment;

public class DaoCompteurEauBatiment extends DaoModele<CompteurEauBatiment> implements Dao<CompteurEauBatiment> {

    @Override
    public List<CompteurEauBatiment> findAll() throws SQLException {
return find(new RequeteSelectCompteurEauBatiment());
    }

@Override
public void update(CompteurEauBatiment obj) throws SQLException {
miseAJour(new RequeteSelectCompteurEauBatiment(), obj);
}

@Override
    public void create(CompteurEauBatiment obj) {
    }

    @Override
    public void delete(CompteurEauBatiment obj) throws SQLException {
    }

    @Override
    protected CompteurEauBatiment creerInstance(ResultSet curseur) throws SQLException {
		// à completer
        return null;
    }
}
