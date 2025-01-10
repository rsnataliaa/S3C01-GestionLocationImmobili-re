package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.*;

public class DaoLogement extends DaoModele<Logement> implements Dao<Logement> {

    @Override
    public List<Logement> findAll() throws SQLException {
        return find(new RequeteSelectLogement());
    }

    @Override
    public void update(Logement obj) throws SQLException {
        Logement logement = new DaoLogement().findById(new RequeteSelectLogementById(), obj.getIDBien());
        if (logement == null) {
            try {
                miseAJour(new RequeteUpdateLogement(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La protection juridique existe déjà dans la BD");
        }
    }

    @Override
    public void create(Logement obj) throws SQLException {
        Logement logement = new DaoLogement().findById(new RequeteSelectLogementById(), obj.getIDBien());
        if (logement == null) {
            try {
                miseAJour(new RequeteCreateLogement(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La protection juridique existe déjà dans la BD");
        }
    }

    @Override
    public void delete(Logement obj) throws SQLException {
        Logement logement = new DaoLogement().findById(new RequeteSelectLogementById(), obj.getIDBien());
        if (logement == null) {
            try {
                miseAJour(new RequeteDeleteLogementByID(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La protection juridique existe déjà dans la BD");
        }
    }

    @Override
    protected Logement creerInstance(ResultSet curseur) throws SQLException {
        try {
            String ID = curseur.getString("IDBien");
            String NumFiscal = curseur.getString("NumeroFiscal");
            String compAddr = curseur.getString("ComplementAdresse");
            float Surface = curseur.getFloat("Surface");
            String Statut = curseur.getString("StatutDuBien");
            Batiment Bat = new DaoBatiment().findById(new RequeteSelectBatiment(), curseur.getString("IDBatiment"));
            String IDBienAssocie = curseur.getString("IDBienAssocier");
            int nbPiece = curseur.getInt("NbDePiece");
            return new Logement(ID, NumFiscal, Surface, Statut, compAddr, Bat, IDBienAssocie, nbPiece);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
