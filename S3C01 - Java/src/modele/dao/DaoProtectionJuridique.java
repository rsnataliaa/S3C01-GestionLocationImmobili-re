package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.Requete;
import modele.dao.requetes.RequeteSelectProtectionJuridique;

public class DaoProtectionJuridique extends DaoModele<ProtectionJuridique> implements Dao<ProtectionJuridique> {

    @Override
    public List<ProtectionJuridique> findAll() throws SQLException {
        return find(new RequeteSelectProtectionJuridique());
    }

    @Override
    public void update(ProtectionJuridique obj) throws SQLException {
        miseAJour(new RequeteSelectProtectionJuridique(), obj);
    }

    @Override
    public void create(ProtectionJuridique obj) {
    }

    @Override
    public void delete(ProtectionJuridique obj) throws SQLException {
    }

    @Override
    protected ProtectionJuridique creerInstance(ResultSet curseur) throws SQLException {
        // à completer
        return null;
    }
}
