package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.*;

public class DaoFactureTravaux extends DaoModele<FactureTravaux> implements Dao<FactureTravaux> {

    /**
     * Récupère toutes les factures de travaux présentes dans la base de données.
     *
     * @return Une liste de toutes les factures de travaux dans la base de données.
     * @throws SQLException Si une erreur survient lors de l'exécution de la requête SQL.
     */
    @Override
    public List<FactureTravaux> findAll() throws SQLException {
        return find(new RequeteSelectFactureTravaux());
    }

    /**
     * Met à jour une facture de travaux dans la base de données.
     *
     * Vérifie si la facture de travaux existe avant de tenter une mise à jour.
     *
     * @param obj La facture de travaux à mettre à jour.
     * @throws SQLException Si une erreur survient lors de la mise à jour de la facture dans la base de données.
     * @throws IllegalArgumentException Si la facture de travaux n'existe pas dans la base de données.
     */
    @Override
    public void update(FactureTravaux obj) throws SQLException {
        // Vérifie si la facture de travaux existe dans la base de données avant de tenter une mise à jour
        FactureTravaux factureTravaux = new DaoFactureTravaux().findById(new RequeteSelectFactureTravauxById(), obj.getNumFacture());
        if (factureTravaux != null) {
            try {
                // Mise à jour de la facture de travaux avec les nouvelles informations
                miseAJour(new RequeteUpdateFactureTravaux(), obj);
            } catch (SQLException e) {
                e.printStackTrace();  // Affiche l'erreur si une exception survient
            }
        } else {
            // Lève une exception si la facture de travaux n'existe pas dans la base de données
            throw new IllegalArgumentException("La factureTravaux ne doit pas être vide et doit exister dans la BD");
        }
    }

    /**
     * Crée une nouvelle facture de travaux dans la base de données.
     *
     * Vérifie si la facture de travaux existe déjà avant d'effectuer l'insertion.
     *
     * @param obj La facture de travaux à créer.
     * @throws SQLException Si une erreur survient lors de l'insertion de la facture dans la base de données.
     * @throws IllegalArgumentException Si la facture de travaux existe déjà dans la base de données.
     */
    @Override
    public void create(FactureTravaux obj) throws SQLException {
        // Vérifie si la facture de travaux n'existe pas déjà avant d'effectuer l'insertion
        FactureTravaux factureTravaux = new DaoFactureTravaux().findById(new RequeteSelectFactureTravauxById(), obj.getNumFacture());
        if (factureTravaux == null) {
            try {
                // Insertion de la nouvelle facture de travaux dans la base de données
                miseAJour(new RequeteCreateFactureTravaux(), obj);
            } catch (SQLException e) {
                e.printStackTrace();  // Affiche l'erreur si une exception survient
            }
        } else {
            // Lève une exception si la facture de travaux existe déjà dans la base de données
            throw new IllegalArgumentException("La FactureTravaux existe déjà dans la BD");
        }
    }

    /**
     * Supprime une facture de travaux de la base de données.
     *
     * Vérifie si la facture de travaux existe avant d'essayer de la supprimer.
     *
     * @param obj La facture de travaux à supprimer.
     * @throws SQLException Si une erreur survient lors de la suppression de la facture de travaux dans la base de données.
     * @throws IllegalArgumentException Si la facture de travaux n'existe pas dans la base de données.
     */
    @Override
    public void delete(FactureTravaux obj) throws SQLException {
        // Vérifie si la facture de travaux existe avant d'essayer de la supprimer
        FactureTravaux factureTravaux = new DaoFactureTravaux().findById(new RequeteSelectFactureTravauxById(), obj.getNumFacture());
        if (factureTravaux != null) {
            try {
                // Suppression de la facture de travaux dans la base de données
                miseAJour(new RequeteDeleteFactureTravauxById(), obj);
            } catch (SQLException e) {
                e.printStackTrace();  // Affiche l'erreur si une exception survient
            }
        } else {
            // Lève une exception si la facture de travaux n'existe pas dans la base de données
            throw new IllegalArgumentException("La factureTravaux ne doit pas être vide et doit exister dans la BD");
        }
    }

    /**
     * Crée une instance de FactureTravaux à partir d'un ResultSet (résultat de la requête SQL).
     *
     * @param curseur Le ResultSet contenant les données de la facture de travaux.
     * @return L'objet FactureTravaux créé à partir des données du ResultSet.
     * @throws SQLException Si une erreur survient lors de la récupération des données du ResultSet.
     */
    @Override
    protected FactureTravaux creerInstance(ResultSet curseur) throws SQLException {
        try {
            // Récupère les données de la facture de travaux à partir du ResultSet
            String Num = curseur.getString("NumFacture");
            float Montant = curseur.getFloat("MontantTTC");
            String NatureTravaux = curseur.getString("NatureTravaux");
            float MontantNonDeductible = curseur.getFloat("MontantNonDeductible");
            float Reduction = curseur.getFloat("Reduction");
            String DatePaiement = String.valueOf(curseur.getString("DatePayement")).replaceFirst(" 00:00:00", "");

            // Récupère les objets Devis et Bien associés à la facture
            Devis devis = new DaoDevis().findById(new RequeteSelectDevisById(), curseur.getString("NumDevis"));
            Bien bien = new DaoBien().findById(new RequeteSelectBienById(), curseur.getString("IDBien"));

            // Crée une nouvelle instance de FactureTravaux avec les données récupérées
            FactureTravaux FT = new FactureTravaux(Num, Montant, NatureTravaux, MontantNonDeductible, Reduction, DatePaiement, devis, bien);

            // Définit les autres propriétés de la facture de travaux à partir des données récupérées
            FT.setMontantADeclarer(curseur.getObject("montantADeclarer", Float.class));
            FT.setTravauxActifON(curseur.getString("TravauxActifON").equals("O"));

            return FT;  // Retourne l'objet FactureTravaux créé
        } catch (SQLException e) {
            e.printStackTrace();  // Affiche l'erreur si une exception survient lors de la création de la facture de travaux
            return null;  // Retourne null si une exception est lancée
        }
    }
}
