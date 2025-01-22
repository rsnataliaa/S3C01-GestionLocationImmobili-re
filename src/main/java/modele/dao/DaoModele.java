package modele.dao;

import modele.dao.requetes.Requete;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import utils.CictOracleDataSource;

/**
 * Classe abstraite représentant un modèle de DAO générique.
 * Fournit des méthodes de base pour effectuer des opérations CRUD (Create, Read, Update, Delete) dans la base de données.
 * Les classes concrètes doivent implémenter la méthode abstraite `creerInstance` pour créer des instances d'entités spécifiques à partir d'un ResultSet.
 */
public abstract class DaoModele<T> implements Dao<T> {

    /**
     * Méthode abstraite à implémenter dans les classes concrètes pour créer une instance de l'entité à partir d'un ResultSet.
     *
     * @param curseur Le ResultSet contenant les données extraites de la base de données.
     * @return Une instance de l'entité correspondant au ResultSet.
     * @throws SQLException Si une erreur survient lors de l'extraction des données.
     */
    protected abstract T creerInstance(ResultSet curseur) throws SQLException;

    /**
     * Exécute une requête SELECT et renvoie une liste d'objets T.
     *
     * @param prSt L'objet PreparedStatement contenant la requête SQL préparée.
     * @return Une liste d'objets de type T.
     * @throws SQLException Si une erreur survient lors de l'exécution de la requête.
     */
    protected List<T> select(PreparedStatement prSt) throws SQLException {
        List<T> res = new ArrayList<T>();
        try {
            ResultSet rs = prSt.executeQuery();  // Exécution de la requête
            while (rs.next()) {
                res.add(creerInstance(rs));  // Transformation du ResultSet en entité
            }
            rs.close();  // Fermeture du ResultSet
        } finally {
            prSt.close();  // Fermeture du PreparedStatement
        }
        return res;
    }

    /**
     * Met à jour ou insère des données dans la base de données via une requête préparée.
     *
     * @param req La requête SQL contenant les instructions d'insertion ou de mise à jour.
     * @param donnee L'objet de type T à insérer ou mettre à jour dans la base de données.
     * @return Le nombre de lignes affectées par la requête d'insertion ou de mise à jour.
     * @throws SQLException Si une erreur survient lors de l'exécution de la requête.
     */
    public int miseAJour(Requete<T> req, T donnee) throws SQLException {
        // Récupère la connexion à la base de données
        Connection con = CictOracleDataSource.getConnectionBD();
        PreparedStatement prSt = null;
        try {
            // Prépare la requête à exécuter
            prSt = con.prepareStatement(req.requete());
        } catch (SQLException e) {
            e.printStackTrace();
        }
        // Paramétrage de la requête avec les données de l'entité
        req.parametres(prSt, donnee);
        int res = prSt.executeUpdate();  // Exécution de la requête d'update
        prSt.close();  // Fermeture du PreparedStatement
        return res;
    }

    /**
     * Exécute une requête SELECT et renvoie une liste d'objets T.
     *
     * @param req La requête SQL contenant l'instruction SELECT.
     * @param id Identifiants utilisés comme paramètres pour la requête.
     * @return Une liste d'objets de type T.
     * @throws SQLException Si une erreur survient lors de l'exécution de la requête.
     */
    public List<T> find(Requete<T> req, String... id) throws SQLException {
        // Récupère la connexion à la base de données
        Connection con = CictOracleDataSource.getConnectionBD();
        PreparedStatement prSt = null;
        try {
            // Prépare la requête à exécuter
            prSt = con.prepareStatement(req.requete());
        } catch (SQLException e) {
            e.printStackTrace();
        }
        // Paramétrage de la requête avec les identifiants
        req.parametres(prSt, id);
        // Exécution de la requête SELECT et transformation des résultats en entités
        List<T> res = select(prSt);
        prSt.close();  // Fermeture du PreparedStatement
        return res;
    }

    /**
     * Exécute une requête SELECT pour retrouver une entité unique à partir de son identifiant.
     *
     * @param req La requête SQL contenant l'instruction SELECT.
     * @param id L'identifiant utilisé pour la recherche de l'entité.
     * @return L'objet de type T correspondant à l'identifiant donné, ou null si non trouvé.
     * @throws SQLException Si une erreur survient lors de l'exécution de la requête.
     */
    public T findById(Requete<T> req, String... id) throws SQLException {
        // Exécute la recherche et récupère les résultats sous forme de liste
        List<T> res = find(req, id);

        // Si des résultats ont été trouvés, retourne le premier
        if (!res.isEmpty()) {
            return res.get(0);
        }
        return null;  // Retourne null si aucun résultat n'est trouvé
    }
}
