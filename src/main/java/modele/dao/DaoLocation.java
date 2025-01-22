package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.*;

public class DaoLocation extends DaoModele<Location> implements Dao<Location> {

    /**
     * Récupère toutes les locations présentes dans la base de données.
     *
     * @return Liste des objets Location extraits de la base de données.
     * @throws SQLException Si une erreur survient lors de l'accès à la base de données.
     */
    @Override
    public List<Location> findAll() throws SQLException {
        return find(new RequeteSelectLocation());
    }

    /**
     * Met à jour une location dans la base de données.
     *
     * @param obj L'objet Location à mettre à jour.
     * @throws SQLException Si une erreur survient lors de l'accès à la base de données.
     * @throws IllegalArgumentException Si la location n'existe pas dans la base de données.
     */
    @Override
    public void update(Location obj) throws SQLException {
        // Vérifie si la location existe dans la base de données avant de tenter la mise à jour
        Location location = new DaoLocation().findById(new RequeteSelectLocationById(), obj.getIDContrat());
        if (location != null) {
            try {
                // Mise à jour de la location dans la base de données
                miseAJour(new RequeteUpdateLocation(), obj);
            } catch (SQLException e) {
                e.printStackTrace();  // Affiche l'exception en cas d'erreur
            }
        } else {
            // Lève une exception si la location n'existe pas dans la base de données
            throw new IllegalArgumentException("Impossible de Update : La location n'est pas dans la BD");
        }
    }

    /**
     * Crée une nouvelle location dans la base de données.
     *
     * @param obj L'objet Location à créer.
     * @throws SQLException Si une erreur survient lors de l'accès à la base de données.
     * @throws IllegalArgumentException Si la location existe déjà dans la base de données.
     */
    @Override
    public void create(Location obj) throws SQLException {
        // Vérifie si la location n'existe pas déjà avant d'effectuer l'insertion
        Location location = new DaoLocation().findById(new RequeteSelectLocationById(), obj.getIDContrat());
        if (location == null) {
            try {
                // Insertion de la location dans la base de données
                miseAJour(new RequeteCreateLocation(), obj);
            } catch (SQLException e) {
                e.printStackTrace();  // Affiche l'exception en cas d'erreur
            }
        } else {
            // Lève une exception si la location existe déjà dans la base de données
            throw new IllegalArgumentException("Impossible de Create : La location existe déjà dans la BD");
        }
    }

    /**
     * Supprime une location de la base de données.
     *
     * @param obj L'objet Location à supprimer.
     * @throws SQLException Si une erreur survient lors de l'accès à la base de données.
     * @throws IllegalArgumentException Si la location n'existe pas dans la base de données.
     */
    @Override
    public void delete(Location obj) throws SQLException {
        // Vérifie si la location existe avant de tenter de la supprimer
        Location location = new DaoLocation().findById(new RequeteSelectLocationById(), obj.getIDContrat());
        if (location != null) {
            try {
                // Suppression de la location dans la base de données
                miseAJour(new RequeteDeleteLocationByID(), obj);
            } catch (SQLException e) {
                e.printStackTrace();  // Affiche l'exception en cas d'erreur
            }
        } else {
            // Lève une exception si la location n'existe pas dans la base de données
            throw new IllegalArgumentException("Impossible de Supprimer : La location n'est pas dans la BD");
        }
    }

    /**
     * Crée une instance de Location à partir d'un ResultSet (résultat d'une requête SQL).
     *
     * @param curseur Le ResultSet contenant les données de la location à créer.
     * @return L'objet Location créé à partir des données du ResultSet.
     * @throws SQLException Si une erreur survient lors de la création de l'objet Location.
     */
    @Override
    protected Location creerInstance(ResultSet curseur) throws SQLException {
        try {
            // Récupère les informations spécifiques de la location à partir du ResultSet
            Bail bail = new DaoBail().findById(new RequeteSelectBailById(), curseur.getString("IDContrat"));
            String dateFinBail = curseur.getString("DateFinBail").replaceFirst(" 00:00:00", "");
            String DateDernierLoyer = curseur.getString("DernierLoyerPayer").replaceFirst(" 00:00:00", "");
            float paiementAEffectuer = curseur.getFloat("PaiementsAEffectuer");
            Locataire loc = new DaoLocataire().findById(new RequeteSelectLocataireById(), curseur.getString("IDLocataire"));

            // Crée et retourne une nouvelle instance de Location avec les données récupérées
            Location location = new Location(bail, dateFinBail, DateDernierLoyer, paiementAEffectuer, loc);
            location.setPaiementAJour(curseur.getString("PaiementsAJour").equals("O"));

            return location;
        } catch (SQLException e) {
            e.printStackTrace();  // Affiche l'exception en cas d'erreur
            return null;  // Retourne null si une erreur survient lors de la création de l'objet Location
        }
    }
}
