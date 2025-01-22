package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.*;

public class DaoLocataire extends DaoModele<Locataire> implements Dao<Locataire> {

    /**
     * Récupère tous les locataires présents dans la base de données.
     *
     * @return Liste des objets Locataire extraits de la base de données.
     * @throws SQLException Si une erreur survient lors de l'accès à la base de données.
     */
    @Override
    public List<Locataire> findAll() throws SQLException {
        return find(new RequeteSelectLocataire());
    }

    /**
     * Met à jour un locataire dans la base de données.
     *
     * @param obj L'objet Locataire à mettre à jour.
     * @throws SQLException Si une erreur survient lors de l'accès à la base de données.
     * @throws IllegalArgumentException Si le locataire n'existe pas dans la base de données.
     */
    @Override
    public void update(Locataire obj) throws SQLException {
        // Vérifie si le locataire existe dans la base de données avant de tenter la mise à jour
        Locataire locataire = new DaoLocataire().findById(new RequeteSelectLocataireById(), obj.getIDLocataire());
        if (locataire != null) {
            try {
                // Mise à jour du locataire dans la base de données
                miseAJour(new RequeteUpdateLocataire(), obj);
            } catch (SQLException e) {
                e.printStackTrace();  // Affiche l'exception en cas d'erreur
            }
        } else {
            // Lève une exception si le locataire n'existe pas dans la base de données
            throw new IllegalArgumentException("Le locataire existe déjà dans la BD");
        }
    }

    /**
     * Crée un nouveau locataire dans la base de données.
     *
     * @param obj L'objet Locataire à créer.
     * @throws SQLException Si une erreur survient lors de l'accès à la base de données.
     * @throws IllegalArgumentException Si le locataire existe déjà dans la base de données.
     */
    @Override
    public void create(Locataire obj) throws SQLException {
        // Vérifie si le locataire n'existe pas déjà avant d'effectuer l'insertion
        Locataire locataire = new DaoLocataire().findById(new RequeteSelectLocataireById(), obj.getIDLocataire());
        if (locataire == null) {
            try {
                // Insertion du locataire dans la base de données
                miseAJour(new RequeteCreateLocataire(), obj);
            } catch (SQLException e) {
                e.printStackTrace();  // Affiche l'exception en cas d'erreur
            }
        } else {
            // Lève une exception si le locataire existe déjà dans la base de données
            throw new IllegalArgumentException("Le locataire existe déjà dans la BD");
        }
    }

    /**
     * Supprime un locataire de la base de données.
     *
     * @param obj L'objet Locataire à supprimer.
     * @throws SQLException Si une erreur survient lors de l'accès à la base de données.
     * @throws IllegalArgumentException Si le locataire n'existe pas dans la base de données.
     */
    @Override
    public void delete(Locataire obj) throws SQLException {
        // Vérifie si le locataire existe avant de tenter de le supprimer
        Locataire locataire = new DaoLocataire().findById(new RequeteSelectLocataireById(), obj.getIDLocataire());
        if (locataire != null) {
            try {
                // Suppression du locataire dans la base de données
                miseAJour(new RequeteDeleteLocataireByID(), obj);
            } catch (SQLException e) {
                e.printStackTrace();  // Affiche l'exception en cas d'erreur
            }
        } else {
            // Lève une exception si le locataire n'existe pas dans la base de données
            throw new IllegalArgumentException("Le locataire existe déjà dans la BD");
        }
    }

    /**
     * Crée une instance de Locataire à partir d'un ResultSet (résultat d'une requête SQL).
     *
     * @param curseur Le ResultSet contenant les données du locataire à créer.
     * @return L'objet Locataire créé à partir des données du ResultSet.
     * @throws SQLException Si une erreur survient lors de la création de l'objet Locataire.
     */
    @Override
    protected Locataire creerInstance(ResultSet curseur) throws SQLException {
        try {
            // Récupère les informations spécifiques du locataire à partir du ResultSet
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

            // Crée et retourne une nouvelle instance de Locataire avec les données récupérées
            return new Locataire(IDLocataire, nom, prenom, adresse, codePostal, ville, dateNaissance, numTelephone, email, lieuNaissance, civilite);
        } catch (SQLException e) {
            e.printStackTrace();  // Affiche l'exception en cas d'erreur
            return null;  // Retourne null si une erreur survient lors de la création de l'objet Locataire
        }
    }
}
