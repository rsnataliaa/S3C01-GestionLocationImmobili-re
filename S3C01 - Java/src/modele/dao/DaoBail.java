package modele.dao;

import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.Requete;
import modele.dao.requetes.RequeteSelectBail;
import modele.dao.requetes.RequeteSelectBien;

public class DaoBail extends DaoModele<Bail> implements Dao<Bail> {

    @Override
    public List<Bail> findAll() throws SQLException {
        return find(new RequeteSelectBail());
    }

    @Override
    public void update(Bail obj) throws SQLException {
        miseAJour(new RequeteSelectBail(), obj);
    }

    @Override
    public void create(Bail obj) {
    }

    @Override
    public void delete(Bail obj) throws SQLException {
    }

    @Override
    protected Bail creerInstance(ResultSet curseur) throws SQLException {
        if (curseur.next()) {
            String ID = curseur.getString("IDContrat");
            float Loyer = curseur.getFloat("LoyerTTC");
            float Caution = curseur.getFloat("CautionTTC");
            int IndiceInit = curseur.getInt("IndiceInitial");
            String DateSignatureBail = curseur.getDate("DateSignatureBail").toString();
            float ValeurProvisionInitiale = curseur.getFloat("ValeurProvisionInitiale");
            String StatutBail = curseur.getString("StatutDuBail");
            Bien bien = new DaoBien().findById(new RequeteSelectBien(), curseur.getString("IDBien"));
            return new Bail(ID, Loyer, Caution, IndiceInit, DateSignatureBail, ValeurProvisionInitiale, StatutBail, bien);

            
        } else {
            throw new SQLException("Aucune donnée trouvé pour ce bail");
        }
    }
}
