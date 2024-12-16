package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.Requete;
import modele.dao.requetes.RequeteSelectBail;
import modele.dao.requetes.RequeteSelectBien;
import modele.dao.requetes.RequeteSelectColocation;

public class DaoColocation extends DaoModele<Colocation> implements Dao<Colocation> {

    @Override
    public List<Colocation> findAll() throws SQLException {
        return find(new RequeteSelectColocation());
    }

    @Override
    public void update(Colocation obj) throws SQLException {
        miseAJour(new RequeteSelectColocation(), obj);
    }

    @Override
    public void create(Colocation obj) {
    }

    @Override
    public void delete(Colocation obj) throws SQLException {
    }

    @Override
    protected Colocation creerInstance(ResultSet curseur) throws SQLException {
        if (curseur.next()) {
            String ID = curseur.getString("IDContrat");
            float Loyer = curseur.getFloat("LoyerTTC");
            float Caution = curseur.getFloat("CautionTTC");
            int IndiceInit = curseur.getInt("IndiceInitial");
            String DateSignatureBail = curseur.getDate("DateSignatureBail").toString();
            float ValeurProvisionInitiale = curseur.getFloat("ValeurProvisionInitiale");
            String StatutBail = curseur.getString("StatutDuBail");
            Bien bien = new DaoBien().findById(new RequeteSelectBien(), curseur.getString("IDBien"));
            int nbColocActuel = curseur.getInt("nbActuelColocataire");
            int nbMaxColoc = curseur.getInt("NbMaxColocataire");
            return new Colocation(ID, Loyer, Caution, IndiceInit, DateSignatureBail, ValeurProvisionInitiale, StatutBail, bien, nbColocActuel, nbMaxColoc);

        } else {
            throw new SQLException("Aucune donnée trouvé pour ce bail");
        }
    }
}
