package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.Requete;
import modele.dao.requetes.RequeteSelectBien;
import modele.dao.requetes.RequeteSelectLocataire;
import modele.dao.requetes.RequeteSelectLocation;

public class DaoLocation extends DaoModele<Location> implements Dao<Location> {

    @Override
    public List<Location> findAll() throws SQLException {
        return find(new RequeteSelectLocation());
    }

    @Override
    public void update(Location obj) throws SQLException {
        miseAJour(new RequeteSelectLocation(), obj);
    }

    @Override
    public void create(Location obj) {
    }

    @Override
    public void delete(Location obj) throws SQLException {
    }

    @Override
    protected Location creerInstance(ResultSet curseur) throws SQLException {
        if (curseur.next()) {
            String ID = curseur.getString("IDContrat");
            float Loyer = curseur.getFloat("LoyerTTC");
            float Caution = curseur.getFloat("CautionTTC");
            int IndiceInit = curseur.getInt("IndiceInitial");
            String DateSignBail = String.valueOf(curseur.getString("DateSignatureBail"));
            float ValeurProvInit = curseur.getFloat("ValeurProvisionInitiale");
            String Statut = curseur.getString("StatutDuBail");
            Bien bien = new DaoBien().findById(new RequeteSelectBien(), curseur.getString("IDBien"));
            String dateFinBail = String.valueOf(curseur.getString("DateFinBail"));
            String statutActuelBail = curseur.getString("StatutActuelLocation");
            String DateDernierLoyer = String.valueOf(curseur.getString("DernierLoyerPayer"));

            float paiementAEffectuer = curseur.getFloat("PaiementsAEffectuer");

            Locataire loc = new DaoLocataire().findById(new RequeteSelectLocataire(), curseur.getString("paiementsAJour"));

            return new Location(ID, Loyer, Caution, IndiceInit, DateSignBail, ValeurProvInit,
                    Statut, bien, dateFinBail, statutActuelBail, DateDernierLoyer, paiementAEffectuer, loc);
        } else {
            throw new SQLException("Aucune donnée trouvée pour la Protection Juridique");
        }
    }
}
