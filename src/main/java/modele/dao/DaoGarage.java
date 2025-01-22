package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.*;

public class DaoGarage extends DaoModele<Garage> implements Dao<Garage> {

    /**
     * Récupère tous les garages présents dans la base de données.
     *
     * @return Liste des objets Garage extraits de la base de données.
     * @throws SQLException Si une erreur survient lors de l'accès à la base de données.
     */
    @Override
    public List<Garage> findAll() throws SQLException {
        return find(new RequeteSelectGarage());
    }

    /**
     * Met à jour un garage dans la base de données.
     *
     * @param obj L'objet Garage à mettre à jour.
     * @throws SQLException Si une erreur survient lors de l'accès à la base de données.
     * @throws IllegalArgumentException Si le garage n'existe pas dans la base de données.
     */
    @Override
    public void update(Garage obj) throws SQLException {
        // Vérifie si le garage existe dans la base de données avant de tenter la mise à jour
        Garage garage = new DaoGarage().findById(new RequeteSelectGarageById(), obj.getIDBien());
        if (garage != null) {
            try {
                // Mise à jour du garage dans la base de données
                miseAJour(new RequeteUpdateGarage(), obj);
            } catch (SQLException e) {
                e.printStackTrace();  // Affiche l'exception en cas d'erreur
            }
        } else {
            // Lève une exception si le garage n'existe pas dans la base de données
            throw new IllegalArgumentException("Le garage ne doit pas être vide et doit exister dans la BD");
        }
    }

    /**
     * Crée un nouveau garage dans la base de données.
     *
     * @param obj L'objet Garage à créer.
     * @throws SQLException Si une erreur survient lors de l'accès à la base de données.
     * @throws IllegalArgumentException Si le garage existe déjà dans la base de données.
     */
    @Override
    public void create(Garage obj) throws SQLException {
        // Vérifie si le garage n'existe pas déjà avant d'effectuer l'insertion
        Garage garage = new DaoGarage().findById(new RequeteSelectGarageById(), obj.getIDBien());
        if (garage == null) {
            try {
                // Insertion du garage dans la base de données
                miseAJour(new RequeteCreateGarage(), obj);
            } catch (SQLException e) {
                e.printStackTrace();  // Affiche l'exception en cas d'erreur
            }
        } else {
            // Lève une exception si le garage existe déjà dans la base de données
            throw new IllegalArgumentException("Le garage ne doit pas être vide et doit exister dans la BD");
        }
    }

    /**
     * Supprime un garage de la base de données.
     *
     * @param obj L'objet Garage à supprimer.
     * @throws SQLException Si une erreur survient lors de l'accès à la base de données.
     * @throws IllegalArgumentException Si le garage n'existe pas dans la base de données.
     */
    @Override
    public void delete(Garage obj) throws SQLException {
        // Vérifie si le garage existe avant de tenter de le supprimer
        Garage garage = new DaoGarage().findById(new RequeteSelectGarageById(), obj.getIDBien());
        if (garage != null) {
            try {
                // Suppression du garage dans la base de données
                miseAJour(new RequeteDeleteGarageByID(), obj);
            } catch (SQLException e) {
                e.printStackTrace();  // Affiche l'exception en cas d'erreur
            }
        } else {
            // Lève une exception si le garage n'existe pas dans la base de données
            throw new IllegalArgumentException("Le garage ne doit pas être vide et doit exister dans la BD");
        }
    }

    /**
     * Crée une instance de Garage à partir d'un ResultSet (résultat d'une requête SQL).
     *
     * @param curseur Le ResultSet contenant les données du garage à créer.
     * @return L'objet Garage créé à partir des données du ResultSet.
     * @throws SQLException Si une erreur survient lors de la création de l'objet Garage.
     */
    @Override
    protected Garage creerInstance(ResultSet curseur) throws SQLException {
        try {
            // Récupère l'objet Bien associé au garage basé sur son ID
            Bien bien = new DaoBien().findById(new RequeteSelectBienById(), curseur.getString("IDBien"));
            // Récupère les informations spécifiques du garage
            String acces = curseur.getString("Acces");
            // Crée une nouvelle instance de Garage avec les données récupérées
            return new Garage(bien, acces);
        } catch (SQLException e) {
            e.printStackTrace();  // Affiche l'exception en cas d'erreur
        }
        return null;  // Retourne null si une erreur survient lors de la création de l'objet Garage
    }
}
