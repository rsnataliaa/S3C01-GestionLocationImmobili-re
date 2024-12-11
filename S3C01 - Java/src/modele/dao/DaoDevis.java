package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.Requete;
import modele.dao.requetes.RequeteSelectDevis;

public class DaoDevis extends DaoModele<Devis> implements Dao<Devis> {

    @Override
    public List<Devis> findAll() throws SQLException {
return find(new RequeteSelectDevis());
    }

@Override
public void update(Devis obj) throws SQLException {
miseAJour(new RequeteSelectDevis(), obj);
}

@Override
    public void create(Devis obj) {
    }

    @Override
    public void delete(Devis obj) throws SQLException {
    }

    @Override
    protected Devis creerInstance(ResultSet curseur) throws SQLException {
		// à completer
        return null;
    }
}
