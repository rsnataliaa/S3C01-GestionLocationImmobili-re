package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.*;

public class DaoChargeBatiment extends DaoModele<ChargeBatiment> implements Dao<ChargeBatiment> {

    /**
     * Récupère toutes les charges de bâtiment de la base de données.
     *
     * @return Une liste contenant toutes les charges de bâtiment.
     * @throws SQLException En cas d'erreur de connexion ou de requête SQL.
     */
    @Override
    public List<ChargeBatiment> findAll() throws SQLException {
        return find(new RequeteSelectChargeBatiment());
    }

    /**
     * Met à jour une charge de bâtiment existante dans la base de données.
     *
     * @param obj La charge de bâtiment à mettre à jour.
     * @throws SQLException En cas d'erreur de connexion ou de requête SQL.
     * @throws IllegalArgumentException Si la charge n'existe pas dans la base.
     */
    @Override
    public void update(ChargeBatiment obj) throws SQLException {
        // Vérifie si la charge existe dans la base avant de tenter une mise à jour
        ChargeBatiment chargeBatiment = new DaoChargeBatiment().findById(new RequeteSelectChargeBatimentById(), obj.getIDChargeBatiment());
        if (chargeBatiment != null) {
            try {
                miseAJour(new RequeteUpdateChargeBatiment(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La ChargeBatiment ne doit pas être vide et doit exister dans la BD");
        }
    }

    /**
     * Ajoute une nouvelle charge de bâtiment dans la base de données.
     *
     * @param obj La charge de bâtiment à créer.
     * @throws SQLException En cas d'erreur de connexion ou de requête SQL.
     * @throws IllegalArgumentException Si la charge existe déjà dans la base.
     */
    @Override
    public void create(ChargeBatiment obj) throws SQLException {
        // Vérifie si la charge n'existe pas déjà dans la base avant l'insertion
        ChargeBatiment chargeBatiment = new DaoChargeBatiment().findById(new RequeteSelectChargeBatimentById(), obj.getIDChargeBatiment());
        if (chargeBatiment == null) {
            try {
                miseAJour(new RequeteCreateChargeBatiment(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La ChargeBatiment existe déjà dans la BD");
        }
    }

    /**
     * Supprime une charge de bâtiment existante de la base de données.
     *
     * @param obj La charge de bâtiment à supprimer.
     * @throws SQLException En cas d'erreur de connexion ou de requête SQL.
     * @throws IllegalArgumentException Si la charge n'existe pas dans la base.
     */
    @Override
    public void delete(ChargeBatiment obj) throws SQLException {
        // Vérifie si la charge existe dans la base avant de tenter une suppression
        ChargeBatiment chargeBatiment = new DaoChargeBatiment().findById(new RequeteSelectChargeBatimentById(), obj.getIDChargeBatiment());
        if (chargeBatiment != null) {
            try {
                miseAJour(new RequeteDeleteChargeBatimentById(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La ChargeBatiment ne doit pas être vide et doit exister dans la BD");
        }
    }

    /**
     * Crée une instance de `ChargeBatiment` à partir des données extraites d'un `ResultSet`.
     *
     * @param curseur Résultat de la requête contenant les données de la charge.
     * @return Une instance de `ChargeBatiment`, ou null en cas d'erreur.
     * @throws SQLException En cas d'erreur de lecture des données.
     */
    @Override
    protected ChargeBatiment creerInstance(ResultSet curseur) throws SQLException {
        try {
            // Extraction des données principales de la charge
            String IDChargeBatiment = curseur.getString("IDChargeBatiment"); // Identifiant unique de la charge
            String AnneeCharge = curseur.getString("AnneeCharge"); // Année de la charge
            Integer FrequenceChargeElec = curseur.getInt("FrequenceChargeElec"); // Fréquence des charges électriques
            Integer totalCotisationTaxeFonciere = curseur.getInt("TotalDesCotisations_TF"); // Total des cotisations pour la taxe foncière
            Float OrdureMenagere = curseur.getFloat("OrdureMenagere"); // Montant pour les ordures ménagères
            Float Pourcentage = curseur.getFloat("Pourcentage"); // Pourcentage appliqué
            Integer frequenceChargeEau = curseur.getInt("FrequenceChargeEau"); // Fréquence des charges d'eau

            // Récupération de l'objet Batiment associé
            Batiment batiment = new DaoBatiment().findById(
                    new RequeteSelectBatimentById(), curseur.getString("IDBatiment"));

            // Création de l'objet ChargeBatiment avec les données extraites
            ChargeBatiment chargeBatiment = new ChargeBatiment(IDChargeBatiment, AnneeCharge, FrequenceChargeElec,
                    totalCotisationTaxeFonciere, OrdureMenagere, Pourcentage, frequenceChargeEau, batiment);

            // Ajout des champs supplémentaires
            chargeBatiment.setCBActifON(curseur.getString("CBActifON").equals("O")); // Actif ou non
            chargeBatiment.setMontantElectricite(curseur.getObject("electricite", Float.class));
            chargeBatiment.setMontantADeclarer(curseur.getObject("aDeclarer", Float.class));
            chargeBatiment.setMontantEntretien(curseur.getObject("entretien", Float.class));
            chargeBatiment.setEauConsommation(curseur.getObject("eauConsommation", Integer.class));
            chargeBatiment.setEauTotalFacture(curseur.getObject("eauTotalFacture", Float.class));
            chargeBatiment.setEauMontantBaseCompteur(curseur.getObject("eauCompteur", Float.class));
            chargeBatiment.setEauPrixMoyenConsommation(curseur.getObject("eauPrixMoyenConso", Float.class));

            return chargeBatiment;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
