package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.*;

public class DaoBien extends DaoModele<Bien> implements Dao<Bien> {

    /**
     * Récupère tous les biens de la base de données.
     *
     * @return Une liste contenant tous les biens.
     * @throws SQLException En cas d'erreur de connexion ou de requête SQL.
     */
    @Override
    public List<Bien> findAll() throws SQLException {
        return find(new RequeteSelectBien());
    }

    /**
     * Met à jour un bien existant dans la base de données.
     *
     * @param obj Le bien à mettre à jour.
     * @throws SQLException En cas d'erreur de connexion ou de requête SQL.
     * @throws IllegalArgumentException Si le bien n'existe pas dans la base.
     */
    @Override
    public void update(Bien obj) throws SQLException {
        // Vérifie si le bien existe dans la base avant de tenter une mise à jour
        Bien bien = new DaoBien().findById(new RequeteSelectBienById(), obj.getIDBien());
        if (bien != null) {
            try {
                miseAJour(new RequeteUpdateBien(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("Le bien ne doit pas être vide et doit exister dans la BD");
        }
    }

    /**
     * Ajoute un nouveau bien dans la base de données.
     *
     * @param obj Le bien à créer.
     * @throws SQLException En cas d'erreur de connexion ou de requête SQL.
     * @throws IllegalArgumentException Si le bien existe déjà dans la base.
     */
    @Override
    public void create(Bien obj) throws SQLException {
        // Vérifie si le bien n'existe pas déjà dans la base avant l'insertion
        Bien bien = new DaoBien().findById(new RequeteSelectBienById(), obj.getIDBien());
        if (bien == null) {
            try {
                miseAJour(new RequeteCreateBien(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("Le bien existe déjà dans la BD");
        }
    }

    /**
     * Supprime un bien existant de la base de données.
     *
     * @param obj Le bien à supprimer.
     * @throws SQLException En cas d'erreur de connexion ou de requête SQL.
     * @throws IllegalArgumentException Si le bien n'existe pas dans la base.
     */
    @Override
    public void delete(Bien obj) throws SQLException {
        // Vérifie si le bien existe dans la base avant de tenter une suppression
        Bien bien = new DaoBien().findById(new RequeteSelectBienById(), obj.getIDBien());
        if (bien != null) {
            try {
                miseAJour(new RequeteDeleteBienById(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("Le bien ne doit pas être vide et doit exister dans la BD");
        }
    }

    /**
     * Crée une instance de `Bien` à partir des données extraites d'un `ResultSet`.
     *
     * @param curseur Résultat de la requête contenant les données du bien.
     * @return Une instance de `Bien`, ou null en cas d'erreur.
     * @throws SQLException En cas d'erreur de lecture des données.
     */
    @Override
    protected Bien creerInstance(ResultSet curseur) throws SQLException {
        try {
            // Extraction des données nécessaires depuis le ResultSet
            String ID = curseur.getString("IDBien"); // Identifiant unique du bien
            String NumFiscal = curseur.getString("NumeroFiscal"); // Numéro fiscal du bien
            String compAddr = curseur.getString("ComplementAdresse"); // Complément d'adresse
            float Surface = curseur.getFloat("Surface"); // Surface en mètres carrés
            String Statut = curseur.getString("StatutDuBien"); // Statut du bien (disponible, loué, etc.)

            // Récupération de l'objet Batiment associé
            Batiment Bat = new DaoBatiment().findById(new RequeteSelectBatimentById(), curseur.getString("IDBatiment"));

            // Récupération de l'identifiant d'un bien associé (s'il existe)
            String IDBienAssocie = curseur.getString("IDBienAssocier");

            // Création de l'objet Bien avec les données extraites
            return new Bien(ID, NumFiscal, Surface, Statut, compAddr, Bat, IDBienAssocie);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
