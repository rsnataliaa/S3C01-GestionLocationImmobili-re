package modele.dao.requetes;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;

/**
 * Classe abstraite Requete qui représente une requête générique pour une entité T.
 * Permet de définir la requête SQL et les paramètres associés, selon les besoins.
 *
 * @param <T> Type de l'entité manipulée par la requête.
 */
public abstract class Requete<T> {

    /**
     * Méthode abstraite qui doit être implémentée pour fournir la requête SQL.
     *
     * @return La chaîne de caractères représentant la requête SQL.
     */
    public abstract String requete();

    /**
     * Méthode pour définir les paramètres d'une requête SQL utilisant un PreparedStatement.
     * Cette méthode est utilisée dans le cas où les paramètres sont fournis sous forme de chaînes.
     *
     * @param prSt PreparedStatement utilisé pour la requête.
     * @param id   Liste des paramètres à insérer dans le PreparedStatement.
     */
    public void parametres(PreparedStatement prSt, String... id) {
    }

    /**
     * Méthode pour définir les paramètres d'une requête SQL utilisant un PreparedStatement.
     * Cette méthode est utilisée dans le cas où un objet de type T est fourni comme paramètre.
     *
     * @param prSt   PreparedStatement utilisé pour la requête.
     * @param donnee L'objet T contenant les données à insérer dans le PreparedStatement.
     */
    public void parametres(PreparedStatement prSt, T donnee) {
    }

    /**
     * Méthode pour définir les paramètres d'une procédure stockée (CallableStatement).
     * Cette méthode est utilisée dans le cas où un objet de type T est fourni comme paramètre.
     *
     * @param csSt   CallableStatement utilisé pour la procédure stockée.
     * @param donnee L'objet T contenant les données à insérer dans le CallableStatement.
     */
    public void parametres(CallableStatement csSt, T donnee) {
    }

    /**
     * Méthode pour définir les paramètres d'une procédure stockée (CallableStatement).
     * Cette méthode est utilisée dans le cas où un objet de type T et des paramètres supplémentaires
     * sous forme de chaînes sont fournis.
     *
     * @param csSt   CallableStatement utilisé pour la procédure stockée.
     * @param donnee L'objet T contenant les données à insérer dans le CallableStatement.
     * @param id     Liste des paramètres supplémentaires à insérer dans le CallableStatement.
     */
    public void parametres(CallableStatement csSt, T donnee, String... id) {
    }
}
