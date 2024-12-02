package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.Requete;
import modele.dao.requetes.RequeteSelectBail;

public class DaoBail extends DaoModele<Bail> implements Dao<Bail> {

    @Override
    public List<Bail> findAll() throws SQLException {
return find(new RequeteSelectBail());
    }

@Override
public void update(Bail obj) throws SQLException {
miseAJour(new RequeteSelectBail(), obj);
}

@Override
    public void create(Bail obj) {
    }

    @Override
    public void delete(Bail obj) throws SQLException {
    }

    @Override
    protected Bail creerInstance(ResultSet curseur) throws SQLException {
		// à completer
        return null;
    }
}
