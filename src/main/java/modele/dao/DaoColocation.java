package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.*;

public class DaoColocation extends DaoModele<Colocation> implements Dao<Colocation> {

    @Override
    public List<Colocation> findAll() throws SQLException {
        return find(new RequeteSelectColocation());
    }

    @Override
    public void update(Colocation obj) throws SQLException {
        Colocation colocation = new DaoColocation().findById(new RequeteSelectColocationById(), obj.getIDContrat());
        if (colocation != null) {
            try {
                miseAJour(new RequeteUpdateColocation(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La colocation ne doit pas être vide et doit exister dans la BD");
        }
    }

    @Override
    public void create(Colocation obj) throws SQLException {
        Colocation colocation = new DaoColocation().findById(new RequeteSelectColocationById(), obj.getIDContrat());
        if (colocation == null) {
            try {
                miseAJour(new RequeteCreateColocation(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La colocation existe déjà dans la BD");
        }
    }

    @Override
    public void delete(Colocation obj) throws SQLException {
        Colocation colocation = new DaoColocation().findById(new RequeteSelectColocationById(), obj.getIDContrat());
        if (colocation != null) {
            try {
                miseAJour(new RequeteDeleteColocationById(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La colocation ne doit pas être vide et doit exister dans la BD");
        }
    }

    @Override
    protected Colocation creerInstance(ResultSet curseur) throws SQLException {
        try{
            String ID = curseur.getString("IDContrat");
            float Loyer = curseur.getFloat("LoyerTTC");
            float Caution = curseur.getFloat("CautionTTC");
            int IndiceInit = curseur.getInt("IndiceInitial");
            String DateSignatureBail = curseur.getDate("DateSignatureBail").toString();
            float ValeurProvisionInitiale = curseur.getFloat("ValeurProvisionInitiale");
            String bailActif = curseur.getString("bailActif");
            boolean BailActifON = bailActif.equals("O");

            Bien bien = new DaoBien().findById(new RequeteSelectBienById(), curseur.getString("IDBien"));

            int nbColocActuel = curseur.getInt("nbActuelColocataire");
            int nbMaxColoc = curseur.getInt("NbMaxColocataire");

            return new Colocation(ID, Loyer, Caution, IndiceInit, DateSignatureBail, ValeurProvisionInitiale, BailActifON, bien, nbColocActuel, nbMaxColoc);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
