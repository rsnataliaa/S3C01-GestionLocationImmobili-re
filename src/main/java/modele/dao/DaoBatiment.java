package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.*;

public class DaoBatiment extends DaoModele<Batiment> implements Dao<Batiment> {

    /**
     * Récupère tous les bâtiments de la base de données.
     *
     * @return Une liste contenant tous les bâtiments.
     * @throws SQLException En cas d'erreur de connexion ou de requête SQL.
     */
    @Override
    public List<Batiment> findAll() throws SQLException {
        return find(new RequeteSelectBatiment());
    }

    /**
     * Met à jour un bâtiment existant dans la base de données.
     *
     * @param obj Le bâtiment à mettre à jour.
     * @throws SQLException En cas d'erreur de connexion ou de requête SQL.
     * @throws IllegalStateException Si le bâtiment n'existe pas dans la base.
     */
    @Override
    public void update(Batiment obj) throws SQLException {
        // Vérifie si le bâtiment existe dans la base avant de tenter une mise à jour
        Batiment batiment = new DaoBatiment().findById(new RequeteSelectBatimentById(), obj.getIDBatiment());
        if (batiment != null) {
            try {
                miseAJour(new RequeteUpdateBatiment(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalStateException("Le bâtiment ne doit pas être vide et doit exister dans la BD");
        }
    }

    /**
     * Ajoute un nouveau bâtiment dans la base de données.
     *
     * @param obj Le bâtiment à créer.
     * @throws SQLException En cas d'erreur de connexion ou de requête SQL.
     * @throws IllegalArgumentException Si le bâtiment existe déjà dans la base.
     */
    @Override
    public void create(Batiment obj) throws SQLException {
        // Vérifie si le bâtiment n'existe pas déjà dans la base avant l'insertion
        Batiment batiment = new DaoBatiment().findById(new RequeteSelectBatimentById(), obj.getIDBatiment());
        if (batiment == null) {
            try {
                miseAJour(new RequeteCreateBatiment(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("Insertion existante pour le bâtiment : " + obj.getIDBatiment());
            throw new IllegalArgumentException("Le bâtiment existe déjà dans la BD");
        }
    }

    /**
     * Supprime un bâtiment existant de la base de données.
     *
     * @param obj Le bâtiment à supprimer.
     * @throws SQLException En cas d'erreur de connexion ou de requête SQL.
     * @throws IllegalArgumentException Si le bâtiment n'existe pas dans la base.
     */
    @Override
    public void delete(Batiment obj) throws SQLException {
        // Vérifie si le bâtiment existe dans la base avant de tenter une suppression
        Batiment batiment = new DaoBatiment().findById(new RequeteSelectBatimentById(), obj.getIDBatiment());
        if (batiment != null) {
            try {
                miseAJour(new RequeteDeleteBatimentById(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("Le bâtiment ne doit pas être vide et doit exister dans la BD");
        }
    }

    /**
     * Crée une instance de `Batiment` à partir des données extraites d'un `ResultSet`.
     *
     * @param curseur Résultat de la requête contenant les données du bâtiment.
     * @return Une instance de `Batiment`, ou null en cas d'erreur.
     * @throws SQLException En cas d'erreur de lecture des données.
     */
    @Override
    protected Batiment creerInstance(ResultSet curseur) throws SQLException {
        try {
            // Extraction des données nécessaires depuis le ResultSet
            String ID = curseur.getString("IDBatiment");
            String Adresse = curseur.getString("Adresse");
            String CodePostal = curseur.getString("CP");
            String Ville = curseur.getString("Ville");
            String Date = String.valueOf(curseur.getDate("DateConstruction"));

            // Création de l'objet `Batiment` avec les données extraites
            Batiment bat = new Batiment(ID, Adresse, CodePostal, Ville, Date);

            // Configuration de l'état actif du bâtiment
            bat.setBatActifON(curseur.getString("BatActifON").equals("O"));

            return bat;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
