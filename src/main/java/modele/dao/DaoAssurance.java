package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.*;

public class DaoAssurance extends DaoModele<Assurance> implements Dao<Assurance> {

    @Override
    public List<Assurance> findAll() throws SQLException {
        return find(new RequeteSelectAssurance());
    }

    @Override
    public void update(Assurance obj) throws SQLException {
        Assurance assurance = new DaoAssurance().findById(new RequeteSelectAssuranceById(), obj.getNumContrat());
        if (assurance != null) {
            try {
                miseAJour(new RequeteUpdateAssurance(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("L'assurance ne doit pas être vide et doit exister dans la BD");
        }
    }

    @Override
    public void create(Assurance obj) throws SQLException {
        Assurance assurance = new DaoAssurance().findById(new RequeteSelectAssuranceById(), obj.getNumContrat());
        if (assurance == null) {
            try {
                miseAJour(new RequeteCreateAssurance(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("L'assurance existe déjà dans la BD");
        }
    }

    @Override
    public void delete(Assurance obj) throws SQLException {
        Assurance assurance = new DaoAssurance().findById(new RequeteSelectAssuranceById(), obj.getNumContrat());
        if (assurance != null) {
            try {
                miseAJour(new RequeteDeleteAssuranceById(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("L'assurance ne doit pas être vide et doit exister dans la BD");
        }
    }

    @Override
    protected Assurance creerInstance(ResultSet curseur) throws SQLException {
        try {
            String nContrat = curseur.getString("numContrat");
            float prime = curseur.getFloat("Prime");
            ProtectionJuridique PJ = new DaoProtectionJuridique().findById(new RequeteSelectProtectionJuridiqueById(), curseur.getString("IDProtectionJuridique"));
            float quotiteJurisprudence = curseur.getFloat("quotiteJurisprudence");
            Float total = curseur.getObject("total", Float.class);
            float augmentation = curseur.getFloat("augmentationTotal");
            String Date = String.valueOf(curseur.getDate("DateAssurance"));
            Batiment BatimentAssocie = new DaoBatiment().findById(new RequeteSelectBatimentById(), curseur.getString("IDBatiment"));
            String IDContratPrec = curseur.getString("numContratPrec");

            Assurance assurance = new Assurance(nContrat, prime, PJ, quotiteJurisprudence, Date, BatimentAssocie, IDContratPrec);
            assurance.setAssuranceActifON(curseur.getString("AssuranceActifON").equals("O"));
            assurance.setMontantQuotite(quotiteJurisprudence);
            assurance.setAugmentationTotale(augmentation);
            assurance.setTotal(total);

            return assurance;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
