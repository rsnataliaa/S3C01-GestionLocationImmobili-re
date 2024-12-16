package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.Requete;
import modele.dao.requetes.RequeteSelectBail;
import modele.dao.requetes.RequeteSelectDevis;

public class DaoDevis extends DaoModele<Devis> implements Dao<Devis> {

    @Override
    public List<Devis> findAll() throws SQLException {
        return find(new RequeteSelectDevis());
    }

    @Override
    public void update(Devis obj) throws SQLException {
        miseAJour(new RequeteSelectDevis(), obj);
    }

    @Override
    public void create(Devis obj) {
    }

    @Override
    public void delete(Devis obj) throws SQLException {
    }

    @Override
    protected Devis creerInstance(ResultSet curseur) throws SQLException {
        if (curseur.next()) {
            String NumDevis = curseur.getString("NumDevis");
            String Entreprise = curseur.getString("Entreprise");
            float Montant = curseur.getFloat("Montant");
            String DateDevis = curseur.getDate("DateDevis").toString();
            String DescriptionTravaux = curseur.getString("DescriptionTravaux");
            return new Devis(NumDevis, Entreprise, Montant, DateDevis, DescriptionTravaux);
        } else {
            throw new SQLException("Aucune donnée trouvé pour ce bail");
        }
    }
}
