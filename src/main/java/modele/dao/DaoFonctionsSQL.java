package modele.dao;

import modele.dao.requetes.Requete;
import utils.CictOracleDataSource;

import java.sql.*;

/**
 * Classe utilitaire pour appeler des fonctions et procédures SQL dans la base de données.
 * Contient des méthodes génériques pour exécuter des fonctions ou procédures stockées avec des paramètres spécifiques.
 */
public class DaoFonctionsSQL {

    /**
     * Appelle une fonction SQL avec un seul paramètre et retourne le résultat.
     *
     * @param req La requête représentant la fonction SQL à appeler.
     * @param donnee L'objet contenant les données à transmettre à la fonction SQL.
     * @param <T> Le type générique de l'objet de données.
     * @return Le résultat de la fonction SQL appelée sous forme d'objet.
     * @throws SQLException Si une erreur survient lors de l'appel à la fonction SQL.
     */
    public <T> Object callSQLFunction(Requete<T> req, T donnee) throws SQLException {

        // Obtient une connexion à la base de données
        Connection con = CictOracleDataSource.getConnectionBD();

        try (CallableStatement csSt = con.prepareCall(req.requete())) {
            // Prépare les paramètres pour la requête SQL
            req.parametres(csSt, donnee);
            // Exécute la fonction SQL
            csSt.execute();

            // Récupère le résultat de la fonction SQL
            Object res =  csSt.getObject(1);

            // Retourne le résultat
            return res;

        } catch (SQLException e) {
            e.printStackTrace();  // Affiche l'exception si une erreur survient
        }
        return null;  // Retourne null si une exception survient
    }

    /**
     * Appelle une fonction SQL avec un ou plusieurs paramètres et retourne le résultat.
     *
     * @param req La requête représentant la fonction SQL à appeler.
     * @param donnee L'objet contenant les données principales à transmettre à la fonction SQL.
     * @param params Paramètres supplémentaires à transmettre à la fonction SQL.
     * @param <T> Le type générique de l'objet de données.
     * @return Le résultat de la fonction SQL appelée sous forme d'objet.
     * @throws SQLException Si une erreur survient lors de l'appel à la fonction SQL.
     */
    public <T> Object callSQLFunction(Requete<T> req, T donnee, String... params) throws SQLException {

        // Obtient une connexion à la base de données
        Connection con = CictOracleDataSource.getConnectionBD();

        try (CallableStatement csSt = con.prepareCall(req.requete())) {
            // Prépare les paramètres pour la requête SQL, y compris les paramètres supplémentaires
            req.parametres(csSt, donnee, params);
            // Exécute la fonction SQL
            csSt.execute();

            // Récupère le résultat de la fonction SQL
            Object res =  csSt.getObject(1);

            // Retourne le résultat
            return res;

        } catch (SQLException e) {
            e.printStackTrace();  // Affiche l'exception si une erreur survient
        }
        return null;  // Retourne null si une exception survient
    }

    /**
     * Appelle une procédure SQL avec un seul paramètre.
     *
     * @param req La requête représentant la procédure SQL à appeler.
     * @param donnee L'objet contenant les données à transmettre à la procédure SQL.
     * @param <T> Le type générique de l'objet de données.
     * @throws SQLException Si une erreur survient lors de l'appel à la procédure SQL.
     */
    public <T> void callSQLProcedure(Requete<T> req, T donnee) throws SQLException {

        // Obtient une connexion à la base de données
        Connection con = CictOracleDataSource.getConnectionBD();

        try (CallableStatement csSt = con.prepareCall(req.requete())) {
            // Prépare les paramètres pour la procédure SQL
            req.parametres(csSt, donnee);
            // Exécute la procédure SQL
            csSt.execute();

        } catch (SQLException e) {
            e.printStackTrace();  // Affiche l'exception si une erreur survient
        }
    }
}
