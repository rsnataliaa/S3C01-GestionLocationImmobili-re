package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.*;

public class DaoChargeLocation extends DaoModele<ChargeLocation> implements Dao<ChargeLocation> {

    /**
     * Récupère toutes les charges de location depuis la base de données.
     *
     * @return Une liste contenant toutes les charges de location.
     * @throws SQLException En cas d'erreur de connexion ou de requête SQL.
     */
    @Override
    public List<ChargeLocation> findAll() throws SQLException {
        return find(new RequeteSelectChargeLocation());
    }

    /**
     * Met à jour une charge de location existante dans la base de données.
     *
     * @param obj La charge de location à mettre à jour.
     * @throws SQLException En cas d'erreur de connexion ou de requête SQL.
     * @throws IllegalArgumentException Si la charge de location n'existe pas dans la base.
     */
    @Override
    public void update(ChargeLocation obj) throws SQLException {
        // Vérifie si la charge de location existe avant de tenter une mise à jour
        ChargeLocation chargeLocation = new DaoChargeLocation().findById(new RequeteSelectChargeLocationById(), obj.getIDChargeLocation());
        if (chargeLocation != null) {
            try {
                miseAJour(new RequeteUpdateChargeLocation(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La ChargeLocation ne doit pas être vide et doit exister dans la BD");
        }
    }

    /**
     * Crée une nouvelle charge de location dans la base de données.
     *
     * @param obj La charge de location à créer.
     * @throws SQLException En cas d'erreur de connexion ou de requête SQL.
     * @throws IllegalArgumentException Si la charge de location existe déjà dans la base.
     */
    @Override
    public void create(ChargeLocation obj) throws SQLException {
        // Vérifie si la charge de location n'existe pas déjà avant l'insertion
        ChargeLocation chargeLocation = new DaoChargeLocation().findById(new RequeteSelectChargeLocationById(), obj.getIDChargeLocation());
        if (chargeLocation == null) {
            try {
                miseAJour(new RequeteCreateChargeLocation(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La ChargeLocation existe déjà dans la BD");
        }
    }

    /**
     * Supprime une charge de location existante dans la base de données.
     *
     * @param obj La charge de location à supprimer.
     * @throws SQLException En cas d'erreur de connexion ou de requête SQL.
     * @throws IllegalArgumentException Si la charge de location n'existe pas dans la base.
     */
    @Override
    public void delete(ChargeLocation obj) throws SQLException {
        // Vérifie si la charge de location existe avant de tenter une suppression
        ChargeLocation chargeLocation = new DaoChargeLocation().findById(new RequeteSelectChargeLocationById(), obj.getIDChargeLocation());
        if (chargeLocation != null) {
            try {
                miseAJour(new RequeteDeleteChargeLocationById(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La ChargeLocation ne doit pas être vide et doit exister dans la BD");
        }
    }

    /**
     * Crée une instance de `ChargeLocation` à partir des données extraites d'un `ResultSet`.
     *
     * @param curseur Résultat de la requête contenant les données de la charge de location.
     * @return Une instance de `ChargeLocation`, ou null en cas d'erreur.
     * @throws SQLException En cas d'erreur de lecture des données.
     */
    @Override
    protected ChargeLocation creerInstance(ResultSet curseur) throws SQLException {
        try {
            // Extraction des champs depuis le ResultSet
            String iDChargeLocation = curseur.getString("IDChargeLocation"); // Identifiant unique de la charge de location
            String dateCharge = String.valueOf(curseur.getDate("DateCharge")); // Date de la charge
            int nbMois = curseur.getInt("NbMoisOccupation"); // Nombre de mois d'occupation
            int nouvelIndice = curseur.getInt("NouvelIndice"); // Nouvel indice du compteur
            int ancienIndice = curseur.getInt("AncienIndice"); // Ancien indice du compteur
            // Récupération des objets associés
            Bail bail = new DaoBail().findById(new RequeteSelectBailById(), curseur.getString("IDContrat"));
            ChargeBatiment chargeBatiment = new DaoChargeBatiment().findById(new RequeteSelectChargeBatimentById(), curseur.getString("IDChargeBatiment"));

            // Création de l'instance ChargeLocation
            ChargeLocation chargeLoc = new ChargeLocation(iDChargeLocation, dateCharge, nbMois, nouvelIndice, ancienIndice, bail, chargeBatiment);

            // Assignation des champs optionnels
            chargeLoc.setCLActifON(curseur.getString("CLActifON").equals("O"));
            chargeLoc.setConsommation(curseur.getObject("consommation", Float.class));
            chargeLoc.setPrixConso(curseur.getObject("prixConso", Float.class));
            chargeLoc.setLocationEau(curseur.getObject("locationEau", Float.class));
            chargeLoc.setTotalChargeEau(curseur.getObject("totalChargeEau", Float.class));
            chargeLoc.setMontantOrdureMenagere(curseur.getObject("ordureMenagere", Float.class));
            chargeLoc.setMontantElectricite(curseur.getObject("electricite", Float.class));
            chargeLoc.setMontantEntretien(curseur.getObject("entretien", Float.class));
            chargeLoc.setTotalCharges(curseur.getObject("totalCharge", Float.class));
            chargeLoc.setResteACharge(curseur.getObject("resteACharge", Float.class));
            chargeLoc.setNouvelleProvision(curseur.getObject("nouvelleProvision", Float.class));

            return chargeLoc; // Retourne l'instance créée
        } catch (SQLException e) {
            e.printStackTrace();
            return null; // Retourne null en cas d'erreur
        }
    }
}
