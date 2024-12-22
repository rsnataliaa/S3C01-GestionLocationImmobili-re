package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.*;

public class DaoBien extends DaoModele<Bien> implements Dao<Bien> {

    @Override
    public List<Bien> findAll() throws SQLException {
        return find(new RequeteSelectBien());
    }

    @Override
    public void update(Bien obj) throws SQLException {
        Bien bien = new DaoBien().findById(new RequeteSelectBienById(), obj.getIDBien());
        if (bien != null) {
            try {
                miseAJour(new RequeteUpdateBien(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("Le bien ne doit pas être vide et doit exister dans la BD");
        }
    }

    @Override
    public void create(Bien obj) throws SQLException {
        Bien bien = new DaoBien().findById(new RequeteSelectBienById(), obj.getIDBien());
        if (bien == null) {
            try {
                miseAJour(new RequeteCreateBien(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("Le bien existe déjà dans la BD");
        }
    }

    @Override
    public void delete(Bien obj) throws SQLException {
        Bien bien = new DaoBien().findById(new RequeteSelectBienById(), obj.getIDBien());
        if (bien != null) {
            try {
                miseAJour(new RequeteDeleteBienById(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("Le bien ne doit pas être vide et doit exister dans la BD");
        }
    }

    @Override
    protected Bien creerInstance(ResultSet curseur) throws SQLException {
        if (curseur.next()) {
            String ID = curseur.getString("IDBien");
            String NumFiscal = curseur.getString("NumeroFiscal");
            String compAddr = curseur.getString("ComplementAdresse");
            float Surface = curseur.getFloat("Surface");
            String Statut = curseur.getString("StatutDuBien");
            Batiment Bat = new DaoBatiment().findById(new RequeteSelectBatimentById(), curseur.getString("IDBatiment"));
            Bien BienAssocie = new DaoBien().findById(new RequeteSelectBienById(), curseur.getString("IDBienAssocier"));

            return new Bien(ID, NumFiscal, Surface, Statut, compAddr, Bat, BienAssocie);
        } else {
            throw new SQLException("Aucune donnée trouvé pour ce bien");
        }
    }
}
