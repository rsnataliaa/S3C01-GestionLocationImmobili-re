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
        if (logement != null) {
            try {
                miseAJour(new RequeteUpdateLogement(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("Le logement ne doit pas être vide et doit exister dans la BD");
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
            throw new IllegalArgumentException("Le logement existe déjà dans la BD");
        }
    }

    @Override
    public void delete(Logement obj) throws SQLException {
        Logement logement = new DaoLogement().findById(new RequeteSelectLogementById(), obj.getIDBien());
        if (logement != null) {
            try {
                miseAJour(new RequeteDeleteLogementByID(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("Le logement ne doit pas être vide et doit exister dans la BD");
        }
    }

    @Override
    protected Logement creerInstance(ResultSet curseur) throws SQLException {
        try {
            Bien bien = new DaoBien().findById(new RequeteSelectBienById(), curseur.getString("IDBien"));
            int nbPiece = curseur.getInt("NbDePiece");

            Logement logement = new Logement(bien, nbPiece);

            logement.setStringEquipements(curseur.getString("Equipements"));

            return logement;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
