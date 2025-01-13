package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.*;

public class DaoBail extends DaoModele<Bail> implements Dao<Bail> {

    @Override
    public List<Bail> findAll() throws SQLException {
        return find(new RequeteSelectBail());
    }

    @Override
    public void update(Bail obj) throws SQLException {
        Bail bail = new DaoBail().findById(new RequeteSelectBailById(), obj.getIDContrat());
        if (bail != null) {
            try {
                miseAJour(new RequeteUpdateBail(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("Le bail ne doit pas être vide et doit exister dans la BD");
        }
    }

    @Override
    public void create(Bail obj) throws SQLException {
        Bail bail = new DaoBail().findById(new RequeteSelectBailById(), obj.getIDContrat());
        if (bail == null) {
            try {
                miseAJour(new RequeteCreateBail(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("Le bail existe déjà dans la BD");
        }
    }

    @Override
    public void delete(Bail obj) throws SQLException {
        Bail bail = new DaoBail().findById(new RequeteSelectBailById(), obj.getIDContrat());
        if (bail != null) {
            try {
                miseAJour(new RequeteDeleteBailById(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("Le bail ne doit pas être vide et doit exister dans la BD");
        }
    }

    @Override
    protected Bail creerInstance(ResultSet curseur) throws SQLException {
        try {
            String ID = curseur.getString("IDContrat");
            float Loyer = curseur.getFloat("LoyerTTC");
            float Caution = curseur.getFloat("CautionTTC");
            int IndiceInit = curseur.getInt("IndiceInitial");
            String DateSignatureBail = curseur.getDate("DateSignatureBail").toString();
            float ValeurProvisionInitiale = curseur.getFloat("ValeurProvisionInitiale");
            String bailActif = curseur.getString("BailActifON");
            boolean BailActifON = bailActif.equals("O");
            Bien bien = new DaoBien().findById(new RequeteSelectBienById(), curseur.getString("IDBien"));

            return new Bail(ID, Loyer, Caution, IndiceInit, DateSignatureBail, ValeurProvisionInitiale, BailActifON, bien);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
