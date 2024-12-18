package modele.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import JDBC.CictOracleDataSource;
import modele.*;
import modele.dao.requetes.*;

import static JDBC.CictOracleDataSource.getConnectionBD;

public class DaoAssurance extends DaoModele<Assurance> implements Dao<Assurance> {

    @Override
    public List<Assurance> findAll() throws SQLException {
        return find(new RequeteSelectAssurance());
    }

    @Override
    public void update(Assurance obj) throws SQLException {
        miseAJour(new RequeteSelectAssurance(), obj);
    }

    @Override
    public void create(Assurance obj) throws SQLException {
        Assurance assurance = new DaoAssurance().findById(new RequeteSelectAssurance(), obj.getNumContrat());
        if (assurance == null) {
            Connection con = getConnectionBD();
            PreparedStatement ps = null;
            try {
                RequeteCreateAssurance query = new RequeteCreateAssurance();
                query.parametres(ps, assurance);
                ps = con.prepareStatement(query.requete());
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void delete(Assurance obj) throws SQLException {
        // TODO À faire
    }

    @Override
    protected Assurance creerInstance(ResultSet curseur) throws SQLException {
        if (curseur.next()) {
            String nContrat = curseur.getString("numContrat");
            float prime = curseur.getFloat("Prime");
            ProtectionJuridique PJ = new DaoProtectionJuridique().findById(new RequeteSelectProtectionJuridique(), curseur.getString("IDProtectionJuridique"));
            float quotiteJurisprudence = curseur.getFloat("quotiteJurisprudence");

            float total = curseur.getFloat("total");
            float augmentation = curseur.getFloat("augmentationTotal");

            String Date = String.valueOf(curseur.getDate("Date"));
            Batiment BatimentAssocie = new DaoBatiment().findById(new RequeteSelectBatiment(), curseur.getString("IDBatiment"));
            Assurance ContratPrec = new DaoAssurance().findById(new RequeteSelectAssurance(), curseur.getString("numContratPrec"));

            Assurance assurance = new Assurance(nContrat, prime, PJ, quotiteJurisprudence, Date, BatimentAssocie, ContratPrec);
            assurance.setAugmentationTotale(augmentation);
            assurance.setTotal(total);

            return assurance;
        } else {
            throw new SQLException("Aucune donnée trouvée pour l'assurance");
        }
    }
}
