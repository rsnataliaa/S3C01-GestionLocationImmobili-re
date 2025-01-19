package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.*;

public class DaoLocation extends DaoModele<Location> implements Dao<Location> {

    @Override
    public List<Location> findAll() throws SQLException {
        return find(new RequeteSelectLocation());
    }

    @Override
    public void update(Location obj) throws SQLException {
        Location location = new DaoLocation().findById(new RequeteSelectLocationById(), obj.getIDContrat());
        if (location != null) {
            try {
                miseAJour(new RequeteUpdateLocation(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("Impossible de Update : La location n'est pas dans la BD");
        }
    }

    @Override
    public void create(Location obj) throws SQLException {
        Location location = new DaoLocation().findById(new RequeteSelectLocationById(), obj.getIDContrat());
        if (location == null) {
            try {
                miseAJour(new RequeteCreateLocation(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("Impossible de Create : La location existe déjà dans la BD");
        }
    }

    @Override
    public void delete(Location obj) throws SQLException {
        Location location = new DaoLocation().findById(new RequeteSelectLocationById(), obj.getIDContrat());
        if (location != null) {
            try {
                miseAJour(new RequeteDeleteLocationByID(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("Impossible de Supprimer : La location n'est pas dans la BD");
        }
    }

    @Override
    protected Location creerInstance(ResultSet curseur) throws SQLException {
        try {
            Bail bail = new DaoBail().findById(new RequeteSelectBailById(), curseur.getString("IDContrat"));
            String dateFinBail = curseur.getString("DateFinBail").replaceFirst(" 00:00:00","");
            String DateDernierLoyer = curseur.getString("DernierLoyerPayer").replaceFirst(" 00:00:00","");
            float paiementAEffectuer = curseur.getFloat("PaiementsAEffectuer");
            Locataire loc = new DaoLocataire().findById(new RequeteSelectLocataireById(), curseur.getString("IDLocataire"));

            Location location = new Location(bail, dateFinBail, DateDernierLoyer, paiementAEffectuer, loc);
            location.setPaiementAJour(curseur.getString("PaiementsAJour").equals("O"));

            return location;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
