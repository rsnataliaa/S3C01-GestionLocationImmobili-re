package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.*;

public class DaoProvision extends DaoModele<Provision> implements Dao<Provision> {

    @Override
    public List<Provision> findAll() throws SQLException {
        return find(new RequeteSelectProvision());
    }

    @Override
    public void update(Provision obj) throws SQLException {
        Provision provision = new DaoProvision().findById(new RequeteSelectProvisionById(), obj.getIDProvision());
        if (provision != null) {
            try {
                miseAJour(new RequeteUpdateProvision(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La Provision ne doit pas être vide et doit exister dans la BD");
        }
    }

    @Override
    public void create(Provision obj) throws SQLException {
        Provision provision = new DaoProvision().findById(new RequeteSelectProvisionById(), obj.getIDProvision());
        if (provision == null) {
            try {
                miseAJour(new RequeteCreateProvision(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La Provision existe déjà dans la BD");
        }
    }

    @Override
    public void delete(Provision obj) throws SQLException {
        Provision provision = new DaoProvision().findById(new RequeteSelectProvisionById(), obj.getIDProvision());
        if (provision != null) {
            try {
                miseAJour(new RequeteDeleteProvisionByID(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La Provision ne doit pas être vide et doit exister dans la BD");
        }
    }

    @Override
    protected Provision creerInstance(ResultSet curseur) throws SQLException {
        try {
            String IDProvision = curseur.getString("IDProvision");
            float ValeurProvision = curseur.getFloat("ValeurProvision");
            String DebutProvision = String.valueOf((curseur.getString("DebutProvision")));
            String FinProvision = String.valueOf((curseur.getString("FinProvision")));
            Bail bail = new DaoBail().findById(new RequeteSelectBailById(), curseur.getString("IDContrat"));
            return new Provision(IDProvision, ValeurProvision, DebutProvision, FinProvision, bail);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
