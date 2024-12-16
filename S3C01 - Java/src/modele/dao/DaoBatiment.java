package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

import modele.*;
import modele.dao.requetes.Requete;
import modele.dao.requetes.RequeteSelectBatiment;

public class DaoBatiment extends DaoModele<Batiment> implements Dao<Batiment> {

    @Override
    public List<Batiment> findAll() throws SQLException {
        return find(new RequeteSelectBatiment());
    }

    @Override
    public void update(Batiment obj) throws SQLException {
        miseAJour(new RequeteSelectBatiment(), obj);
    }

    @Override
    public void create(Batiment obj) {
    }

    @Override
    public void delete(Batiment obj) throws SQLException {
    }

    @Override
    protected Batiment creerInstance(ResultSet curseur) throws SQLException {
        if (curseur.next()) {
            String ID = curseur.getString("IDBatiment");
            String Adresse = curseur.getString("Adresse");
            String CodePostal = curseur.getString("CP");
            String Ville = curseur.getString("Ville");
            String Date = String.valueOf(curseur.getDate("Date"));

            return new Batiment(ID, Adresse, CodePostal, Ville, Date);
        } else {
            throw new SQLException("Aucune données trouvé pour le bâtiment");
        }
    }
}
