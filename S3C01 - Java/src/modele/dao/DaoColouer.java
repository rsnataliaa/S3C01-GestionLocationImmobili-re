package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.Requete;
import modele.dao.requetes.RequeteSelectColouer;

public class DaoColouer extends DaoModele<Colouer> implements Dao<Colouer> {

    @Override
    public List<Colouer> findAll() throws SQLException {
return find(new RequeteSelectColouer());
    }

@Override
public void update(Colouer obj) throws SQLException {
miseAJour(new RequeteSelectColouer(), obj);
}

@Override
    public void create(Colouer obj) {
    }

    @Override
    public void delete(Colouer obj) throws SQLException {
    }

    @Override
    protected Colouer creerInstance(ResultSet curseur) throws SQLException {
		// à completer
        return null;
    }
}
