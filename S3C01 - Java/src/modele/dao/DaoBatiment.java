package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.Requete;
import modele.dao.requetes.RequeteSelectBatiment;

public class DaoBatiment extends DaoModele<Batiment> implements Dao<Batiment> {

    @Override
    public List<Batiment> findAll() throws SQLException {
return find(new RequeteSelectBatiment());
    }

@Override
public void update(Batiment obj) throws SQLException {
miseAJour(new RequeteSelectBatiment(), obj);
}

@Override
    public void create(Batiment obj) {
    }

    @Override
    public void delete(Batiment obj) throws SQLException {
    }

    @Override
    protected Batiment creerInstance(ResultSet curseur) throws SQLException {
		// à completer
        return null;
    }
}
