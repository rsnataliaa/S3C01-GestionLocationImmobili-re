package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.*;

public class DaoChargeElecBatiment extends DaoModele<ChargeElecBatiment> implements Dao<ChargeElecBatiment> {

    /**
     * Récupère toutes les charges électriques des bâtiments depuis la base de données.
     *
     * @return Une liste contenant toutes les charges électriques des bâtiments.
     * @throws SQLException En cas d'erreur de connexion ou de requête SQL.
     */
    @Override
    public List<ChargeElecBatiment> findAll() throws SQLException {
        return find(new RequeteSelectChargeElecBatiment());
    }

    /**
     * Met à jour une charge électrique de bâtiment existante dans la base de données.
     *
     * @param obj La charge électrique de bâtiment à mettre à jour.
     * @throws SQLException En cas d'erreur de connexion ou de requête SQL.
     * @throws IllegalArgumentException Si la charge n'existe pas dans la base.
     */
    @Override
    public void update(ChargeElecBatiment obj) throws SQLException {
        // Vérifie si la charge existe avant de tenter une mise à jour
        ChargeElecBatiment chargeElecBatiment = new DaoChargeElecBatiment().findById(
                new RequeteSelectChargeElecBatimentById(), obj.getIDChargeElecBatiment()
        );
        if (chargeElecBatiment != null) {
            try {
                miseAJour(new RequeteUpdateChargeElecBatiment(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La ChargeElecBatiment ne doit pas être vide et doit exister dans la BD");
        }
    }

    /**
     * Crée une nouvelle charge électrique de bâtiment dans la base de données.
     *
     * @param obj La charge électrique de bâtiment à créer.
     * @throws SQLException En cas d'erreur de connexion ou de requête SQL.
     * @throws IllegalArgumentException Si la charge existe déjà dans la base.
     */
    @Override
    public void create(ChargeElecBatiment obj) throws SQLException {
        // Vérifie si la charge n'existe pas déjà avant l'insertion
        ChargeElecBatiment chargeElecBatiment = new DaoChargeElecBatiment().findById(
                new RequeteSelectChargeElecBatimentById(), obj.getIDChargeElecBatiment()
        );
        if (chargeElecBatiment == null) {
            try {
                miseAJour(new RequeteCreateChargeElecBatiment(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La ChargeElecBatiment existe déjà dans la BD");
        }
    }

    /**
     * Supprime une charge électrique de bâtiment existante dans la base de données.
     *
     * @param obj La charge électrique de bâtiment à supprimer.
     * @throws SQLException En cas d'erreur de connexion ou de requête SQL.
     * @throws IllegalArgumentException Si la charge n'existe pas dans la base.
     */
    @Override
    public void delete(ChargeElecBatiment obj) throws SQLException {
        // Vérifie si la charge existe avant de tenter une suppression
        ChargeElecBatiment chargeElecBatiment = new DaoChargeElecBatiment().findById(
                new RequeteSelectChargeElecBatimentById(), obj.getIDChargeElecBatiment()
        );
        if (chargeElecBatiment != null) {
            try {
                miseAJour(new RequeteDeleteChargeElecBatimentById(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La ChargeElecBatiment ne doit pas être vide et doit exister dans la BD");
        }
    }

    /**
     * Crée une instance de `ChargeElecBatiment` à partir des données extraites d'un `ResultSet`.
     *
     * @param curseur Résultat de la requête contenant les données de la charge électrique.
     * @return Une instance de `ChargeElecBatiment`, ou null en cas d'erreur.
     * @throws SQLException En cas d'erreur de lecture des données.
     */
    @Override
    protected ChargeElecBatiment creerInstance(ResultSet curseur) throws SQLException {
        try {
            // Extraction des champs depuis le ResultSet
            String id = curseur.getString("IDChargeElec"); // Identifiant unique de la charge électrique
            String moisCharge = curseur.getString("MoisCharge"); // Mois de la charge
            float valeurCharge = curseur.getFloat("ValeurCharge"); // Valeur totale de la charge
            // Récupération de l'objet ChargeBatiment associé
            ChargeBatiment chargeBatiment = new DaoChargeBatiment().findById(
                    new RequeteSelectChargeBatimentById(), curseur.getString("IDChargeBatiment")
            );

            // Création et retour de l'instance
            return new ChargeElecBatiment(id, moisCharge, valeurCharge, chargeBatiment);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
