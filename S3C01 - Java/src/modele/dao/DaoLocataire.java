package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.Requete;
import modele.dao.requetes.RequeteSelectLocataire;

public class DaoLocataire extends DaoModele<Locataire> implements Dao<Locataire> {

    @Override
    public List<Locataire> findAll() throws SQLException {
        return find(new RequeteSelectLocataire());
    }

    @Override
    public void update(Locataire obj) throws SQLException {
        miseAJour(new RequeteSelectLocataire(), obj);
    }

    @Override
    public void create(Locataire obj) {
    }

    @Override
    public void delete(Locataire obj) throws SQLException {
    }

    @Override
    protected Locataire creerInstance(ResultSet curseur) throws SQLException {
        if (curseur.next()) {
            String IDLocataire = curseur.getString("IDLocataire");
            String nom = curseur.getString("Nom");
            String prenom = curseur.getString("Prenom");
            String adresse = curseur.getString("Adresse");
            String codePostal = curseur.getString("CP");
            String ville = curseur.getString("Ville");
            String dateNaissance = curseur.getString("DateDeNaissance");
            String numTelephone = curseur.getString("Telephone");
            String email = curseur.getString("Mail");
            String lieuNaissance = curseur.getString("Lieu_De_Naissance");
            String civilite = curseur.getString("Civilite");
            return new Locataire(IDLocataire, nom, prenom, adresse, codePostal, ville, dateNaissance, numTelephone, email, lieuNaissance, civilite);
        } else {
            throw new SQLException("Aucune donnée trouvée pour le locataire");
        }
    }
}
