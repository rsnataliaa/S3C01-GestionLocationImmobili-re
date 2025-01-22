package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.*;

public class DaoDevis extends DaoModele<Devis> implements Dao<Devis> {

    /**
     * Récupère tous les devis depuis la base de données.
     *
     * @return Une liste de tous les objets `Devis`.
     * @throws SQLException En cas d'erreur lors de l'exécution de la requête SQL.
     */
    @Override
    public List<Devis> findAll() throws SQLException {
        return find(new RequeteSelectDevis());
    }

    /**
     * Met à jour un devis existant dans la base de données.
     *
     * @param obj L'objet `Devis` contenant les nouvelles valeurs à mettre à jour.
     * @throws SQLException En cas d'erreur SQL ou si le devis n'existe pas.
     */
    @Override
    public void update(Devis obj) throws SQLException {
        // Vérifie si le devis existe avant de tenter une mise à jour
        Devis devis = new DaoDevis().findById(new RequeteSelectDevisById(), obj.getNumDevis());
        if (devis != null) {
            try {
                // Exécute la mise à jour en utilisant la requête correspondante
                miseAJour(new RequeteUpdateDevis(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            // Lève une exception si le devis n'existe pas dans la base de données
            throw new IllegalArgumentException("Le devis ne doit pas être vide et doit exister dans la BD");
        }
    }

    /**
     * Crée un nouveau devis dans la base de données.
     *
     * @param obj L'objet `Devis` à insérer.
     * @throws SQLException En cas d'erreur SQL ou si le devis existe déjà.
     */
    @Override
    public void create(Devis obj) throws SQLException {
        // Vérifie que le devis n'existe pas déjà dans la base de données
        Devis devis = new DaoDevis().findById(new RequeteSelectDevisById(), obj.getNumDevis());
        if (devis == null) {
            try {
                // Exécute l'insertion en utilisant la requête correspondante
                miseAJour(new RequeteCreateDevis(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            // Lève une exception si le devis existe déjà
            throw new IllegalArgumentException("Le devis existe déjà dans la BD");
        }
    }

    /**
     * Supprime un devis existant de la base de données.
     *
     * @param obj L'objet `Devis` à supprimer.
     * @throws SQLException En cas d'erreur SQL ou si le devis n'existe pas.
     */
    @Override
    public void delete(Devis obj) throws SQLException {
        // Vérifie si le devis existe avant de tenter une suppression
        Devis devis = new DaoDevis().findById(new RequeteSelectDevisById(), obj.getNumDevis());
        if (devis != null) {
            try {
                // Exécute la suppression en utilisant la requête correspondante
                miseAJour(new RequeteDeleteDevisById(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            // Lève une exception si le devis n'existe pas
            throw new IllegalArgumentException("Le devis ne doit pas être vide et doit exister dans la BD");
        }
    }

    /**
     * Crée une instance de `Devis` à partir des données extraites d'un `ResultSet`.
     *
     * @param curseur Le `ResultSet` contenant les données du devis.
     * @return Une instance de `Devis`, ou null en cas d'erreur.
     * @throws SQLException En cas d'erreur lors de la lecture des données.
     */
    @Override
    protected Devis creerInstance(ResultSet curseur) throws SQLException {
        try {
            // Extraction des champs nécessaires depuis le curseur
            String NumDevis = curseur.getString("NumDevis"); // Identifiant unique du devis
            String Entreprise = curseur.getString("Entreprise"); // Nom de l'entreprise
            float Montant = curseur.getFloat("Montant"); // Montant total du devis
            String DateDevis = curseur.getDate("DateDevis").toString(); // Date de création du devis
            String DescriptionTravaux = curseur.getString("DescriptionTravaux"); // Description des travaux associés

            // Retourne une nouvelle instance de `Devis` avec les données récupérées
            return new Devis(NumDevis, Entreprise, Montant, DateDevis, DescriptionTravaux);
        } catch (SQLException e) {
            // Affiche une trace en cas d'erreur et retourne null
            e.printStackTrace();
            return null;
        }
    }
}
