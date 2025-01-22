package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.*;

public class DaoCompteurEauBatiment extends DaoModele<CompteurEauBatiment> implements Dao<CompteurEauBatiment> {

    /**
     * Récupère tous les compteurs d'eau des bâtiments depuis la base de données.
     *
     * @return Une liste contenant tous les compteurs d'eau des bâtiments.
     * @throws SQLException En cas d'erreur lors de l'exécution de la requête.
     */
    @Override
    public List<CompteurEauBatiment> findAll() throws SQLException {
        return find(new RequeteSelectCompteurEauBatiment());
    }

    /**
     * Met à jour un compteur d'eau de bâtiment existant dans la base de données.
     *
     * @param obj L'objet `CompteurEauBatiment` contenant les nouvelles valeurs.
     * @throws SQLException En cas d'erreur SQL ou si le compteur n'existe pas.
     */
    @Override
    public void update(CompteurEauBatiment obj) throws SQLException {
        // Vérifie si le compteur existe avant d'effectuer une mise à jour
        CompteurEauBatiment compteurEauBatiment = new DaoCompteurEauBatiment().findById(new RequeteSelectCompteurEauBatimentById(), obj.getNumCompteur());
        if (compteurEauBatiment != null) {
            try {
                miseAJour(new RequeteUpdateCompteurEauBatiment(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La CompteurEauBatiment ne doit pas être vide et doit exister dans la BD");
        }
    }

    /**
     * Ajoute un nouveau compteur d'eau de bâtiment à la base de données.
     *
     * @param obj L'objet `CompteurEauBatiment` à ajouter.
     * @throws SQLException En cas d'erreur SQL ou si le compteur existe déjà.
     */
    @Override
    public void create(CompteurEauBatiment obj) throws SQLException {
        // Vérifie que le compteur n'existe pas avant l'insertion
        CompteurEauBatiment compteurEauBatiment = new DaoCompteurEauBatiment().findById(new RequeteSelectCompteurEauBatimentById(), obj.getNumCompteur());
        if (compteurEauBatiment == null) {
            try {
                miseAJour(new RequeteCreateCompteurEauBatiment(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La CompteurEauBatiment existe déjà dans la BD");
        }
    }

    /**
     * Supprime un compteur d'eau de bâtiment existant dans la base de données.
     *
     * @param obj L'objet `CompteurEauBatiment` à supprimer.
     * @throws SQLException En cas d'erreur SQL ou si le compteur n'existe pas.
     */
    @Override
    public void delete(CompteurEauBatiment obj) throws SQLException {
        // Vérifie si le compteur existe avant de le supprimer
        CompteurEauBatiment compteurEauBatiment = new DaoCompteurEauBatiment().findById(new RequeteSelectCompteurEauBatimentById(), obj.getNumCompteur());
        if (compteurEauBatiment != null) {
            try {
                miseAJour(new RequeteDeleteCompteurEauBatimentByID(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La CompteurEauBatiment existe déjà dans la BD");
        }
    }

    /**
     * Crée une instance de `CompteurEauBatiment` à partir des données extraites d'un `ResultSet`.
     *
     * @param curseur Le `ResultSet` contenant les données du compteur.
     * @return Une instance de `CompteurEauBatiment`, ou null en cas d'erreur.
     * @throws SQLException En cas d'erreur lors de la lecture des données.
     */
    @Override
    protected CompteurEauBatiment creerInstance(ResultSet curseur) throws SQLException {
        try {
            // Extraction des champs nécessaires depuis le curseur
            String Num = curseur.getString("NumCompteur"); // Identifiant du compteur
            int indice = curseur.getInt("IndiceCompteur"); // Indice du compteur
            Float MontantFacture = curseur.getFloat("MONTANTFACTURE"); // Montant de la facture liée au compteur
            Float fixe = curseur.getFloat("PartieFixe"); // Montant fixe lié au compteur
            String Date = String.valueOf(curseur.getDate("DateChargeEau")); // Date de la charge d'eau
            String numCompteurPrec = curseur.getString("numCompteurPrec"); // Numéro du compteur précédent (si applicable)

            // Récupération de l'objet `ChargeBatiment` associé
            ChargeBatiment chargeBatiment = new DaoChargeBatiment().findById(new RequeteSelectChargeBatimentById(), curseur.getString("IDChargeBatiment"));

            // Création de l'objet `CompteurEauBatiment` avec les données récupérées
            CompteurEauBatiment CptEauBat = new CompteurEauBatiment(Num, indice, MontantFacture, fixe, Date, numCompteurPrec, chargeBatiment);

            // Attribution des champs optionnels
            CptEauBat.setPartieVariable(curseur.getObject("PartieVariable", Float.class)); // Partie variable de la charge d'eau
            CptEauBat.setCEBBatActifON(curseur.getString("CEBBatActifON").equals("O")); // Statut actif ou inactif du compteur

            return CptEauBat; // Retourne l'instance du compteur
        } catch (SQLException e) {
            e.printStackTrace();
            return null; // Retourne null en cas d'erreur
        }
    }
}
