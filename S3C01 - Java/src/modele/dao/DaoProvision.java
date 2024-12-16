package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.Requete;
import modele.dao.requetes.RequeteSelectBail;
import modele.dao.requetes.RequeteSelectProvision;

public class DaoProvision extends DaoModele<Provision> implements Dao<Provision> {

    @Override
    public List<Provision> findAll() throws SQLException {
        return find(new RequeteSelectProvision());
    }

    @Override
    public void update(Provision obj) throws SQLException {
        miseAJour(new RequeteSelectProvision(), obj);
    }

    @Override
    public void create(Provision obj) {
    }

    @Override
    public void delete(Provision obj) throws SQLException {
    }

    @Override
    protected Provision creerInstance(ResultSet curseur) throws SQLException {
        if (curseur.next()) {
            String IDProvision = curseur.getString("IDProvision");
            float ValeurProvision = curseur.getFloat("ValeurProvision");
            String DateProvision = String.valueOf((curseur.getString("DebutProvision")));
            String FinProvision = String.valueOf((curseur.getString("FinProvision")));
            Bail bail = new DaoBail().findById(new RequeteSelectBail(), curseur.getString("IDContrat"));
            return new Provision(IDProvision, ValeurProvision, DateProvision, FinProvision, bail);
        } else {
            throw new SQLException("Aucune donnée trouvée pour les Provisions");
        }
    }
}
