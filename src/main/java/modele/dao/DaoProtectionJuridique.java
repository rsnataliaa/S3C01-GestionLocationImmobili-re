package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.*;

public class DaoProtectionJuridique extends DaoModele<ProtectionJuridique> implements Dao<ProtectionJuridique> {

    /**
     * Récupère toutes les instances de ProtectionJuridique dans la base de données.
     *
     * @return Une liste de toutes les protections juridiques.
     * @throws SQLException Si une erreur survient lors de l'exécution de la requête.
     */
    @Override
    public List<ProtectionJuridique> findAll() throws SQLException {
        return find(new RequeteSelectProtectionJuridique());  // Utilise la requête de sélection pour récupérer toutes les protections juridiques
    }

    /**
     * Met à jour une protection juridique dans la base de données.
     * Vérifie si l'objet existe déjà dans la base avant de procéder à la mise à jour.
     *
     * @param obj L'objet ProtectionJuridique à mettre à jour.
     * @throws SQLException Si une erreur survient lors de la mise à jour de la base de données.
     */
    @Override
    public void update(ProtectionJuridique obj) throws SQLException {
        // Recherche de la protection juridique dans la base par ID
        ProtectionJuridique pj = new DaoProtectionJuridique().findById(new RequeteSelectProtectionJuridiqueById(), obj.getIDProtectionJuridique());
        if (pj != null) {
            try {
                miseAJour(new RequeteUpdateProtectionJuridique(), obj);  // Mise à jour si la protection juridique existe
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La ProtectionJuridique ne doit pas être vide et doit exister dans la BD");
        }
    }

    /**
     * Crée une nouvelle protection juridique dans la base de données.
     * Vérifie si l'objet ProtectionJuridique existe déjà dans la base avant d'insérer.
     *
     * @param obj L'objet ProtectionJuridique à insérer.
     * @throws SQLException Si une erreur survient lors de l'insertion dans la base de données.
     */
    @Override
    public void create(ProtectionJuridique obj) throws SQLException {
        // Recherche de la protection juridique dans la base par ID
        ProtectionJuridique pj = new DaoProtectionJuridique().findById(new RequeteSelectProtectionJuridiqueById(), obj.getIDProtectionJuridique());
        if (pj == null) {
            try {
                miseAJour(new RequeteCreateProtectionJuridique(), obj);  // Création si la protection juridique n'existe pas
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La protection juridique existe déjà dans la BD");
        }
    }

    /**
     * Supprime une protection juridique de la base de données.
     * Vérifie si l'objet existe avant de procéder à la suppression.
     *
     * @param obj L'objet ProtectionJuridique à supprimer.
     * @throws SQLException Si une erreur survient lors de la suppression de la base de données.
     */
    @Override
    public void delete(ProtectionJuridique obj) throws SQLException {
        // Recherche de la protection juridique dans la base par ID
        ProtectionJuridique pj = new DaoProtectionJuridique().findById(new RequeteSelectProtectionJuridiqueById(), obj.getIDProtectionJuridique());
        if (pj != null) {
            try {
                miseAJour(new RequeteDeleteProtectionJuridiqueById(), obj);  // Suppression si la protection juridique existe
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La ProtectionJuridique ne doit pas être vide et doit exister dans la BD");
        }
    }

    /**
     * Crée une instance de ProtectionJuridique à partir des données récupérées d'un ResultSet.
     *
     * @param curseur Le ResultSet contenant les données de la protection juridique.
     * @return L'objet ProtectionJuridique créé.
     * @throws SQLException Si une erreur survient lors de la récupération des données.
     */
    @Override
    protected ProtectionJuridique creerInstance(ResultSet curseur) throws SQLException {
        try {
            // Récupération des différentes propriétés à partir du ResultSet
            String ID = curseur.getString("IDProtectionJuridique");
            float valeur = curseur.getFloat("ValeurPJ");
            int nb = curseur.getInt("nbLogements");
            String date = String.valueOf(curseur.getDate("DatePJ"));
            String IDPJPrec = curseur.getString("IDPJPrec");

            // Création de l'objet ProtectionJuridique avec les données extraites
            ProtectionJuridique PJ = new ProtectionJuridique(ID, valeur, nb, date, IDPJPrec);
            // Paramétrage des propriétés supplémentaires
            PJ.setAugmentationProtectionJuridique(curseur.getObject("augmentationPJ",Float.class));
            PJ.setPJActifON(curseur.getString("PJActifON").equals("O"));

            return PJ;  // Retourne l'instance de ProtectionJuridique
        } catch (SQLException e) {
            e.printStackTrace();
            return null;  // Retourne null en cas d'erreur
        }
    }
}
