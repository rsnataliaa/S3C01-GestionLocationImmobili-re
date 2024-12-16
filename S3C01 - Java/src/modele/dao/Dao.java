package modele.dao;

import java.sql.SQLException;
import java.util.List;

public interface Dao<T> {

    /**
     * Récupère tous les objets.
     * @return une liste contenant tous les objets.
     */
    List<T> findAll() throws SQLException;

    /**
     * Sauvegarde un nouvel objet.
     * @param obj l'objet à sauvegarder.
     */
    void create(T obj) throws SQLException;

    /**
     * Met à jour un objet existant.
     * @param obj l'objet à mettre à jour.
     */
    void update(T obj) throws SQLException;

    /**
     * Supprime un objet par son/ses identifiant(s).
     * @param obj les identifiants de l'objet à supprimer.
     */
    void delete(T obj) throws SQLException;
}