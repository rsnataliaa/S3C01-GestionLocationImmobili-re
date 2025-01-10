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
                miseAJour(new RequeteUpdateGarage(), obj);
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
            String ID = curseur.getString("IDBien");
            String NumFiscal = curseur.getString("NumeroFiscal");
            float Surface = curseur.getFloat("Surface");
            String Statut = curseur.getString("StatutDuBien");
            String compAddr = curseur.getString("ComplementAdresse");
            Batiment Bat = new DaoBatiment().findById(new RequeteSelectBatimentById(), curseur.getString("IDBatiment"));
            String IDBienAssocie = curseur.getString("IDBienAssocier");
            String acces = curseur.getString("Acces");

            return new Garage(ID, NumFiscal, Surface, Statut, compAddr, Bat, IDBienAssocie, acces);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
