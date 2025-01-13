package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.*;

public class DaoGarage extends DaoModele<Garage> implements Dao<Garage> {

    @Override
    public List<Garage> findAll() throws SQLException {
        return find(new RequeteSelectGarage());
    }

    @Override
    public void update(Garage obj) throws SQLException {
        Garage garage = new DaoGarage().findById(new RequeteSelectGarageById(), obj.getIDBien());
        if (garage != null) {
            try {
                miseAJour(new RequeteUpdateGarage(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("Le garage ne doit pas être vide et doit exister dans la BD");
        }
    }

    @Override
    public void create(Garage obj) throws SQLException {
        Garage garage = new DaoGarage().findById(new RequeteSelectGarageById(), obj.getIDBien());
        if (garage == null) {
            try {
                miseAJour(new RequeteCreateGarage(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("Le garage ne doit pas être vide et doit exister dans la BD");
        }
    }

    @Override
    public void delete(Garage obj) throws SQLException {
        Garage garage = new DaoGarage().findById(new RequeteSelectGarageById(), obj.getIDBien());
        if (garage != null) {
            try {
                miseAJour(new RequeteDeleteGarageByID(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("Le garage ne doit pas être vide et doit exister dans la BD");
        }
    }

    @Override
    protected Garage creerInstance(ResultSet curseur) throws SQLException {
        try {
            Bien bien = new DaoBien().findById(new RequeteSelectBienById(), curseur.getString("IDBien"));
            String acces = curseur.getString("Acces");
            return new Garage(bien, acces);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
