package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.Requete;
import modele.dao.requetes.RequeteSelectLogement;

public class DaoLogement extends DaoModele<Logement> implements Dao<Logement> {

    @Override
    public List<Logement> findAll() throws SQLException {
return find(new RequeteSelectLogement());
    }

@Override
public void update(Logement obj) throws SQLException {
miseAJour(new RequeteSelectLogement(), obj);
}

@Override
    public void create(Logement obj) {
    }

    @Override
    public void delete(Logement obj) throws SQLException {
    }

    @Override
    protected Logement creerInstance(ResultSet curseur) throws SQLException {
		// à completer
        return null;
    }
}
