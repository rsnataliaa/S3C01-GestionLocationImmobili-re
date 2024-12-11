package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.Requete;
import modele.dao.requetes.RequeteSelectBien;

public class DaoBien extends DaoModele<Bien> implements Dao<Bien> {

    @Override
    public List<Bien> findAll() throws SQLException {
return find(new RequeteSelectBien());
    }

@Override
public void update(Bien obj) throws SQLException {
miseAJour(new RequeteSelectBien(), obj);
}

@Override
    public void create(Bien obj) {
    }

    @Override
    public void delete(Bien obj) throws SQLException {
    }

    @Override
    protected Bien creerInstance(ResultSet curseur) throws SQLException {
		// à completer
        return null;
    }
}
