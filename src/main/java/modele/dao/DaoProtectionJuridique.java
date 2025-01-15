package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.*;

public class DaoProtectionJuridique extends DaoModele<ProtectionJuridique> implements Dao<ProtectionJuridique> {

    @Override
    public List<ProtectionJuridique> findAll() throws SQLException {
        return find(new RequeteSelectProtectionJuridique());
    }

    @Override
    public void update(ProtectionJuridique obj) throws SQLException {
        ProtectionJuridique pj = new DaoProtectionJuridique().findById(new RequeteSelectProtectionJuridiqueById(), obj.getIDProtectionJuridique());
        if (pj != null) {
            try {
                miseAJour(new RequeteUpdateProtectionJuridique(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La ProtectionJuridique ne doit pas être vide et doit exister dans la BD");
        }
    }

    @Override
    public void create(ProtectionJuridique obj) throws SQLException {
        ProtectionJuridique pj = new DaoProtectionJuridique().findById(new RequeteSelectProtectionJuridiqueById(), obj.getIDProtectionJuridique());
        if (pj == null) {
            try {
                miseAJour(new RequeteCreateProtectionJuridique(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La protection juridique existe déjà dans la BD");
        }
    }

    @Override
    public void delete(ProtectionJuridique obj) throws SQLException {
        ProtectionJuridique pj = new DaoProtectionJuridique().findById(new RequeteSelectProtectionJuridiqueById(), obj.getIDProtectionJuridique());
        if (pj != null) {
            try {
                miseAJour(new RequeteDeleteProtectionJuridiqueById(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La ProtectionJuridique ne doit pas être vide et doit exister dans la BD");
        }
    }

    @Override
    protected ProtectionJuridique creerInstance(ResultSet curseur) throws SQLException {
        try {
            String ID = curseur.getString("IDProtectionJuridique");
            float valeur = curseur.getFloat("ValeurPJ");
            int nb = curseur.getInt("nbLogements");
            String date = String.valueOf(curseur.getDate("DatePJ"));
            String IDPJPrec = curseur.getString("IDPJPrec");

            ProtectionJuridique PJ = new ProtectionJuridique(ID, valeur, nb, date, IDPJPrec);
            PJ.setAugmentationProtectionJuridique(curseur.getObject("augmentationPJ",Float.class));
            PJ.setPJActifON(curseur.getString("PJActifON").equals("O"));

            return PJ;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
