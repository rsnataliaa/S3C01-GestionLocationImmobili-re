package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.*;

public class DaoBail extends DaoModele<Bail> implements Dao<Bail> {

    /**
     * Récupère tous les baux de la base de données.
     *
     * @return Liste contenant tous les baux.
     * @throws SQLException en cas d'erreur de connexion ou de requête.
     */
    @Override
    public List<Bail> findAll() throws SQLException {
        return find(new RequeteSelectBail());
    }

    /**
     * Met à jour un bail existant dans la base de données.
     *
     * @param obj Bail à mettre à jour.
     * @throws SQLException en cas d'erreur de connexion ou de requête.
     * @throws IllegalArgumentException si le bail n'existe pas dans la base.
     */
    @Override
    public void update(Bail obj) throws SQLException {
        // Vérifie si le bail existe dans la base de données avant la mise à jour
        Bail bail = new DaoBail().findById(new RequeteSelectBailById(), obj.getIDContrat());
        if (bail != null) {
            try {
                miseAJour(new RequeteUpdateBail(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("Le bail ne doit pas être vide et doit exister dans la BD");
        }
    }

    /**
     * Ajoute un nouveau bail dans la base de données.
     *
     * @param obj Bail à créer.
     * @throws SQLException en cas d'erreur de connexion ou de requête.
     * @throws IllegalArgumentException si le bail existe déjà dans la base.
     */
    @Override
    public void create(Bail obj) throws SQLException {
        // Vérifie si le bail n'existe pas déjà avant la création
        Bail bail = new DaoBail().findById(new RequeteSelectBailById(), obj.getIDContrat());
        if (bail == null) {
            try {
                miseAJour(new RequeteCreateBail(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("Le bail existe déjà dans la BD");
        }
    }

    /**
     * Supprime un bail existant de la base de données.
     *
     * @param obj Bail à supprimer.
     * @throws SQLException en cas d'erreur de connexion ou de requête.
     * @throws IllegalArgumentException si le bail n'existe pas dans la base.
     */
    @Override
    public void delete(Bail obj) throws SQLException {
        // Vérifie si le bail existe dans la base de données avant de le supprimer
        Bail bail = new DaoBail().findById(new RequeteSelectBailById(), obj.getIDContrat());
        if (bail != null) {
            try {
                miseAJour(new RequeteDeleteBailById(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("Le bail ne doit pas être vide et doit exister dans la BD");
        }
    }

    /**
     * Crée une instance de `Bail` à partir des données extraites d'un `ResultSet`.
     *
     * @param curseur Résultat de requête contenant les données du bail.
     * @return Instance de l'objet `Bail`, ou null en cas d'erreur.
     * @throws SQLException en cas d'erreur de lecture du `ResultSet`.
     */
    @Override
    protected Bail creerInstance(ResultSet curseur) throws SQLException {
        try {
            // Extraction des colonnes nécessaires du ResultSet
            String ID = curseur.getString("IDContrat");
            float Loyer = curseur.getFloat("LoyerTTC");
            float Caution = curseur.getFloat("CautionTTC");
            int IndiceInit = curseur.getInt("IndiceInitial");
            String DateSignatureBail = curseur.getDate("DateSignatureBail").toString();
            float ValeurProvisionInitiale = curseur.getFloat("ValeurProvisionInitiale");

            // Récupération de l'objet Bien associé
            Bien bien = new DaoBien().findById(new RequeteSelectBienById(), curseur.getString("IDBien"));

            // Création de l'objet Bail avec les données extraites
            Bail bail = new Bail(ID, Loyer, Caution, IndiceInit, DateSignatureBail, ValeurProvisionInitiale, bien);

            // Configuration du statut actif du bail
            bail.setBailActifON(curseur.getString("BailActifON").equals("O"));

            return bail;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
