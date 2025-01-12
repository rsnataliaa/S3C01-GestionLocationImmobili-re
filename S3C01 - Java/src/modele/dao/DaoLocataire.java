package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.*;

public class DaoLocataire extends DaoModele<Locataire> implements Dao<Locataire> {

    @Override
    public List<Locataire> findAll() throws SQLException {
        return find(new RequeteSelectLocataire());
    }

    @Override
    public void update(Locataire obj) throws SQLException {
        Locataire locataire = new DaoLocataire().findById(new RequeteSelectLocataireById(), obj.getIDLocataire());
        if (locataire != null) {
            try {
                miseAJour(new RequeteUpdateLocataire(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("Le Locataire ne doit pas être vide et doit exister dans la BD");
        }
    }

    @Override
    public void create(Locataire obj) throws SQLException {
        Locataire locataire = new DaoLocataire().findById(new RequeteSelectLocataireById(), obj.getIDLocataire());
        if (locataire == null) {
            try {
                miseAJour(new RequeteCreateLocataire(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("Le Locataire existe déjà dans la BD");
        }
    }

    @Override
    public void delete(Locataire obj) throws SQLException {
        Locataire locataire = new DaoLocataire().findById(new RequeteSelectLocataireById(), obj.getIDLocataire());
        if (locataire != null) {
            try {
                miseAJour(new RequeteDeleteLocataireByID(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("Le Locataire ne doit pas être vide et doit exister dans la BD");
        }
    }

    @Override
    protected Locataire creerInstance(ResultSet curseur) throws SQLException {
        try {
            String IDLocataire = curseur.getString("IDLocataire");
            String nom = curseur.getString("Nom");
            String prenom = curseur.getString("Prenom");
            String adresse = curseur.getString("Adresse");
            String codePostal = curseur.getString("CP");
            String ville = curseur.getString("Ville");
            String dateNaissance = String.valueOf(curseur.getDate("DateDeNaissance"));
            String numTelephone = curseur.getString("Telephone");
            String email = curseur.getString("Mail");
            String lieuNaissance = curseur.getString("Lieu_De_Naissance");
            String civilite = curseur.getString("Civilite");
            return new Locataire(IDLocataire, nom, prenom, adresse, codePostal, ville, dateNaissance, numTelephone, email, lieuNaissance, civilite);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
