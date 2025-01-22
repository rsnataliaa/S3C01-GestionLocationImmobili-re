package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.*;

public class DaoAssurance extends DaoModele<Assurance> implements Dao<Assurance> {

    /**
     * Récupère toutes les assurances de la base de données.
     *
     * @return Liste contenant toutes les assurances.
     * @throws SQLException en cas d'erreur de connexion ou de requête.
     */
    @Override
    public List<Assurance> findAll() throws SQLException {
        return find(new RequeteSelectAssurance());
    }

    /**
     * Met à jour une assurance existante dans la base de données.
     *
     * @param obj Assurance à mettre à jour.
     * @throws SQLException en cas d'erreur de connexion ou de requête.
     * @throws IllegalArgumentException si l'assurance n'existe pas dans la base.
     */
    @Override
    public void update(Assurance obj) throws SQLException {
        // Vérifie si l'assurance existe dans la base de données avant de la mettre à jour
        Assurance assurance = new DaoAssurance().findById(new RequeteSelectAssuranceById(), obj.getNumContrat());
        if (assurance != null) {
            try {
                miseAJour(new RequeteUpdateAssurance(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("L'assurance ne doit pas être vide et doit exister dans la BD");
        }
    }

    /**
     * Ajoute une nouvelle assurance dans la base de données.
     *
     * @param obj Assurance à créer.
     * @throws SQLException en cas d'erreur de connexion ou de requête.
     * @throws IllegalArgumentException si l'assurance existe déjà dans la base.
     */
    @Override
    public void create(Assurance obj) throws SQLException {
        // Vérifie si l'assurance n'existe pas déjà avant de la créer
        Assurance assurance = new DaoAssurance().findById(new RequeteSelectAssuranceById(), obj.getNumContrat());
        if (assurance == null) {
            try {
                miseAJour(new RequeteCreateAssurance(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("L'assurance existe déjà dans la BD");
        }
    }

    /**
     * Supprime une assurance existante de la base de données.
     *
     * @param obj Assurance à supprimer.
     * @throws SQLException en cas d'erreur de connexion ou de requête.
     * @throws IllegalArgumentException si l'assurance n'existe pas dans la base.
     */
    @Override
    public void delete(Assurance obj) throws SQLException {
        // Vérifie si l'assurance existe dans la base de données avant de la supprimer
        Assurance assurance = new DaoAssurance().findById(new RequeteSelectAssuranceById(), obj.getNumContrat());
        if (assurance != null) {
            try {
                miseAJour(new RequeteDeleteAssuranceById(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("L'assurance ne doit pas être vide et doit exister dans la BD");
        }
    }

    /**
     * Crée une instance d'Assurance à partir d'un résultat de requête (ResultSet).
     *
     * @param curseur Résultat de requête contenant les données de l'assurance.
     * @return Instance de l'objet Assurance, ou null en cas d'erreur.
     * @throws SQLException en cas d'erreur de lecture du ResultSet.
     */
    @Override
    protected Assurance creerInstance(ResultSet curseur) throws SQLException {
        try {
            // Extraction des colonnes du ResultSet
            String nContrat = curseur.getString("numContrat");
            float prime = curseur.getFloat("Prime");

            // Récupération de l'objet ProtectionJuridique associé
            ProtectionJuridique PJ = new DaoProtectionJuridique()
                    .findById(new RequeteSelectProtectionJuridiqueById(), curseur.getString("IDProtectionJuridique"));

            // Extraction des autres colonnes
            float quotiteJurisprudence = curseur.getFloat("quotiteJurisprudence");
            String Date = String.valueOf(curseur.getDate("DateAssurance"));

            // Récupération du bâtiment associé
            Batiment BatimentAssocie = new DaoBatiment()
                    .findById(new RequeteSelectBatimentById(), curseur.getString("IDBatiment"));

            String IDContratPrec = curseur.getString("numContratPrec");

            // Création de l'objet Assurance avec les données extraites
            Assurance assurance = new Assurance(nContrat, prime, PJ, quotiteJurisprudence, Date, BatimentAssocie, IDContratPrec);

            // Configuration des champs supplémentaires
            assurance.setAssuranceActifON(curseur.getString("AssuranceActifON").equals("O")); // Convertit 'O' en true
            assurance.setMontantQuotite(curseur.getObject("montantQuotite", Float.class));    // Champ optionnel
            assurance.setAugmentationTotale(curseur.getObject("augmentationTotal", Float.class)); // Champ optionnel
            assurance.setTotal(curseur.getObject("total", Float.class));                      // Champ optionnel

            return assurance;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
