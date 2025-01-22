package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.*;

public class DaoLogement extends DaoModele<Logement> implements Dao<Logement> {

    /**
     * Récupère tous les logements présents dans la base de données.
     *
     * @return Liste des objets Logement extraits de la base de données.
     * @throws SQLException Si une erreur survient lors de l'accès à la base de données.
     */
    @Override
    public List<Logement> findAll() throws SQLException {
        return find(new RequeteSelectLogement());
    }

    /**
     * Met à jour un logement dans la base de données.
     *
     * @param obj L'objet Logement à mettre à jour.
     * @throws SQLException Si une erreur survient lors de l'accès à la base de données.
     * @throws IllegalArgumentException Si le logement n'existe pas dans la base de données.
     */
    @Override
    public void update(Logement obj) throws SQLException {
        // Vérifie si le logement existe dans la base de données avant de tenter la mise à jour
        Logement logement = new DaoLogement().findById(new RequeteSelectLogementById(), obj.getIDBien());
        if (logement != null) {
            try {
                // Mise à jour du logement dans la base de données
                miseAJour(new RequeteUpdateLogement(), obj);
            } catch (SQLException e) {
                e.printStackTrace();  // Affiche l'exception en cas d'erreur
            }
        } else {
            // Lève une exception si le logement n'existe pas dans la base de données
            throw new IllegalArgumentException("Le logement ne doit pas être vide et doit exister dans la BD");
        }
    }

    /**
     * Crée un nouveau logement dans la base de données.
     *
     * @param obj L'objet Logement à créer.
     * @throws SQLException Si une erreur survient lors de l'accès à la base de données.
     * @throws IllegalArgumentException Si le logement existe déjà dans la base de données.
     */
    @Override
    public void create(Logement obj) throws SQLException {
        // Vérifie si le logement n'existe pas déjà avant d'effectuer l'insertion
        Logement logement = new DaoLogement().findById(new RequeteSelectLogementById(), obj.getIDBien());
        if (logement == null) {
            try {
                // Insertion du logement dans la base de données
                miseAJour(new RequeteCreateLogement(), obj);
            } catch (SQLException e) {
                e.printStackTrace();  // Affiche l'exception en cas d'erreur
            }
        } else {
            // Lève une exception si le logement existe déjà dans la base de données
            throw new IllegalArgumentException("Le logement existe déjà dans la BD");
        }
    }

    /**
     * Supprime un logement de la base de données.
     *
     * @param obj L'objet Logement à supprimer.
     * @throws SQLException Si une erreur survient lors de l'accès à la base de données.
     * @throws IllegalArgumentException Si le logement n'existe pas dans la base de données.
     */
    @Override
    public void delete(Logement obj) throws SQLException {
        // Vérifie si le logement existe avant de tenter de le supprimer
        Logement logement = new DaoLogement().findById(new RequeteSelectLogementById(), obj.getIDBien());
        if (logement != null) {
            try {
                // Suppression du logement dans la base de données
                miseAJour(new RequeteDeleteLogementByID(), obj);
            } catch (SQLException e) {
                e.printStackTrace();  // Affiche l'exception en cas d'erreur
            }
        } else {
            // Lève une exception si le logement n'existe pas dans la base de données
            throw new IllegalArgumentException("Le logement ne doit pas être vide et doit exister dans la BD");
        }
    }

    /**
     * Crée une instance de Logement à partir d'un ResultSet (résultat d'une requête SQL).
     *
     * @param curseur Le ResultSet contenant les données du logement à créer.
     * @return L'objet Logement créé à partir des données du ResultSet.
     * @throws SQLException Si une erreur survient lors de la création de l'objet Logement.
     */
    @Override
    protected Logement creerInstance(ResultSet curseur) throws SQLException {
        try {
            // Récupère les informations spécifiques du bien et du logement à partir du ResultSet
            Bien bien = new DaoBien().findById(new RequeteSelectBienById(), curseur.getString("IDBien"));
            int nbPiece = curseur.getInt("NbDePiece");

            // Crée une nouvelle instance de Logement avec les données récupérées
            Logement logement = new Logement(bien, nbPiece);
            logement.setStringEquipements(curseur.getString("Equipements"));

            return logement;
        } catch (SQLException e) {
            e.printStackTrace();  // Affiche l'exception en cas d'erreur
            return null;  // Retourne null si une erreur survient lors de la création de l'objet Logement
        }
    }
}
