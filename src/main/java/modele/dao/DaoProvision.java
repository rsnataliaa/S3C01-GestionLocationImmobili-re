package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.*;

public class DaoProvision extends DaoModele<Provision> implements Dao<Provision> {

    /**
     * Récupère toutes les instances de Provision dans la base de données.
     *
     * @return Une liste de toutes les provisions.
     * @throws SQLException Si une erreur survient lors de l'exécution de la requête.
     */
    @Override
    public List<Provision> findAll() throws SQLException {
        return find(new RequeteSelectProvision());  // Utilise la requête de sélection pour récupérer toutes les provisions
    }

    /**
     * Met à jour une provision dans la base de données.
     * Vérifie si l'objet existe déjà dans la base avant de procéder à la mise à jour.
     *
     * @param obj L'objet Provision à mettre à jour.
     * @throws SQLException Si une erreur survient lors de la mise à jour de la base de données.
     */
    @Override
    public void update(Provision obj) throws SQLException {
        // Recherche de la provision dans la base par ID
        Provision provision = new DaoProvision().findById(new RequeteSelectProvisionById(), obj.getIDProvision());
        if (provision != null) {
            try {
                miseAJour(new RequeteUpdateProvision(), obj);  // Mise à jour si la provision existe
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La provision n'existe pas dans la BD");
        }
    }

    /**
     * Crée une nouvelle provision dans la base de données.
     * Vérifie si l'objet Provision existe déjà dans la base avant d'insérer.
     *
     * @param obj L'objet Provision à insérer.
     * @throws SQLException Si une erreur survient lors de l'insertion dans la base de données.
     */
    @Override
    public void create(Provision obj) throws SQLException {
        // Recherche de la provision dans la base par ID
        Provision provision = new DaoProvision().findById(new RequeteSelectProvisionById(), obj.getIDProvision());
        if (provision == null) {
            try {
                miseAJour(new RequeteCreateProvision(), obj);  // Création si la provision n'existe pas
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La provision existe déjà dans la BD");
        }
    }

    /**
     * Supprime une provision de la base de données.
     * Vérifie si l'objet existe avant de procéder à la suppression.
     *
     * @param obj L'objet Provision à supprimer.
     * @throws SQLException Si une erreur survient lors de la suppression de la base de données.
     */
    @Override
    public void delete(Provision obj) throws SQLException {
        // Recherche de la provision dans la base par ID
        Provision provision = new DaoProvision().findById(new RequeteSelectProvisionById(), obj.getIDProvision());
        if (provision != null) {
            try {
                miseAJour(new RequeteDeleteProvisionByID(), obj);  // Suppression si la provision existe
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("Impossible de Supprimer : La provision n'existe pas dans la BD");
        }
    }

    /**
     * Crée une instance de Provision à partir des données récupérées d'un ResultSet.
     *
     * @param curseur Le ResultSet contenant les données de la provision.
     * @return L'objet Provision créé.
     * @throws SQLException Si une erreur survient lors de la récupération des données.
     */
    @Override
    protected Provision creerInstance(ResultSet curseur) throws SQLException {
        try {
            // Récupération des différentes propriétés à partir du ResultSet
            String IDProvision = curseur.getString("IDProvision");
            float ValeurProvision = curseur.getFloat("ValeurProvision");
            String DebutProvision = curseur.getString("DebutProvision").replaceFirst(" 00:00:00","");
            String FinProvision = curseur.getString("FinProvision").replaceFirst(" 00:00:00","");
            Bail bail = new DaoBail().findById(new RequeteSelectBailById(), curseur.getString("IDContrat"));

            // Création de l'objet Provision avec les données extraites
            Provision prov = new Provision(IDProvision, ValeurProvision, DebutProvision, FinProvision, bail);
            // Paramétrage de la propriété ProvisionActifON
            prov.setProvisionActifON(curseur.getString("ProvisionActifON").equals("O"));

            return prov;  // Retourne l'instance de Provision
        } catch (SQLException e) {
            e.printStackTrace();
            return null;  // Retourne null en cas d'erreur
        }
    }
}
