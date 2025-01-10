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
        if (location == null) {
            try {
                miseAJour(new RequeteUpdateLocation(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La protection juridique existe déjà dans la BD");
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
            throw new IllegalArgumentException("La protection juridique existe déjà dans la BD");
        }
    }

    @Override
    public void delete(Location obj) throws SQLException {
        Location location = new DaoLocation().findById(new RequeteSelectLocationById(), obj.getIDContrat());
        if (location == null) {
            try {
                miseAJour(new RequeteDeleteLocationByID(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La protection juridique existe déjà dans la BD");
        }
    }

    @Override
    protected Location creerInstance(ResultSet curseur) throws SQLException {
        try {
            String ID = curseur.getString("IDContrat");
            float Loyer = curseur.getFloat("LoyerTTC");
            float Caution = curseur.getFloat("CautionTTC");
            int IndiceInit = curseur.getInt("IndiceInitial");
            String DateSignBail = String.valueOf(curseur.getString("DateSignatureBail"));
            float ValeurProvInit = curseur.getFloat("ValeurProvisionInitiale");
            String Statut = curseur.getString("StatutDuBail");

            Bien bien = new DaoBien().findById(new RequeteSelectBien(), curseur.getString("IDBien"));

            String dateFinBail = String.valueOf(curseur.getString("DateFinBail"));
            String DateDernierLoyer = String.valueOf(curseur.getString("DernierLoyerPayer"));
            String paiementsAJour = String.valueOf(curseur.getString("PaiementsAJour"));
            float paiementAEffectuer = curseur.getFloat("PaiementsAEffectuer");
            Locataire loc = new DaoLocataire().findById(new RequeteSelectLocataire(), curseur.getString("IDLocataire"));
            Location location = new Location(ID, Loyer, Caution, IndiceInit, DateSignBail, ValeurProvInit,
                    Statut, bien, dateFinBail, DateDernierLoyer, paiementAEffectuer, loc);
            if (paiementsAJour.equals("O")) location.setPaiementAJour(true);
            if (paiementsAJour.equals("N")) location.setPaiementAJour(false);
            return location;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
