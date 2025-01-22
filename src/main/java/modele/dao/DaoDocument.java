package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.*;

public class DaoDocument extends DaoModele<Document> implements Dao<Document> {

    /**
     * Récupère tous les documents présents dans la base de données.
     *
     * @return Une liste de tous les documents dans la base de données.
     * @throws SQLException Si une erreur survient lors de l'exécution de la requête SQL.
     */
    @Override
    public List<Document> findAll() throws SQLException {
        return find(new RequeteSelectDocument());
    }

    /**
     * Met à jour un document dans la base de données.
     * Vérifie si le document existe avant de tenter une mise à jour.
     *
     * @param obj Le document à mettre à jour.
     * @throws SQLException             Si une erreur survient lors de la mise à jour du document dans la base de données.
     * @throws IllegalArgumentException Si le document n'existe pas dans la base de données.
     */
    @Override
    public void update(Document obj) throws SQLException {
        // Vérifie si le document existe dans la base de données avant de tenter une mise à jour
        Document doc = new DaoDocument().findById(new RequeteSelectDocumentById(), obj.getIDDocument());
        if (doc != null) {
            try {
                // Mise à jour du document avec les nouvelles informations
                miseAJour(new RequeteUpdateDocument(), obj);
            } catch (SQLException e) {
                e.printStackTrace();  // Affiche l'erreur si une exception survient
            }
        } else {
            // Lève une exception si le document n'existe pas dans la base de données
            throw new IllegalArgumentException("Le document existe déjà dans la BD");
        }
    }

    /**
     * Crée un nouveau document dans la base de données.
     * Vérifie si le document existe déjà avant d'effectuer l'insertion.
     *
     * @param obj Le document à créer.
     * @throws SQLException             Si une erreur survient lors de l'insertion du document dans la base de données.
     * @throws IllegalArgumentException Si le document existe déjà dans la base de données.
     */
    @Override
    public void create(Document obj) throws SQLException {
        // Vérifie si le document n'existe pas déjà avant d'effectuer l'insertion
        Document doc = new DaoDocument().findById(new RequeteSelectDocumentById(), obj.getIDDocument());
        if (doc == null) {
            try {
                // Insertion du nouveau document dans la base de données
                miseAJour(new RequeteCreateDocument(), obj);
            } catch (SQLException e) {
                e.printStackTrace();  // Affiche l'erreur si une exception survient
            }
        } else {
            // Lève une exception si le document existe déjà dans la base de données
            throw new IllegalArgumentException("Le document existe déjà dans la BD");
        }
    }

    /**
     * Supprime un document de la base de données.
     * Vérifie si le document existe avant d'essayer de le supprimer.
     *
     * @param obj Le document à supprimer.
     * @throws SQLException             Si une erreur survient lors de la suppression du document dans la base de données.
     * @throws IllegalArgumentException Si le document n'existe pas dans la base de données.
     */
    @Override
    public void delete(Document obj) throws SQLException {
        // Vérifie si le document existe avant d'essayer de le supprimer
        Document doc = new DaoDocument().findById(new RequeteSelectDocumentById(), obj.getIDDocument());
        if (doc != null) {
            try {
                // Suppression du document dans la base de données
                miseAJour(new RequeteDeleteDocumentByID(), obj);
            } catch (SQLException e) {
                e.printStackTrace();  // Affiche l'erreur si une exception survient
            }
        } else {
            // Lève une exception si le document n'existe pas dans la base de données
            throw new IllegalArgumentException("La protection juridique existe déjà dans la BD");
        }
    }

    /**
     * Crée une instance de Document à partir d'un ResultSet (résultat de la requête SQL).
     *
     * @param curseur Le ResultSet contenant les données du document.
     * @return L'objet Document créé à partir des données du ResultSet.
     * @throws SQLException Si une erreur survient lors de la récupération des données du ResultSet.
     */
    @Override
    protected Document creerInstance(ResultSet curseur) throws SQLException {
        try {
            // Récupère l'objet Bail associé au document, basé sur l'IDContrat
            Bail bail = new DaoBail().findById(new RequeteSelectBail(), curseur.getString("IDContrat"));

            // Récupère les données du document à partir du ResultSet
            String IDDocument = curseur.getString("IDDocument");
            String NomDocument = curseur.getString("NomDocument");
            String TypeDocument = curseur.getString("TypeDocument");
            String LienDocument = curseur.getString("LienDocument");
            String dateAjout = curseur.getString("dateAjout");

            // Crée une nouvelle instance de Document avec les données récupérées
            Document doc = new Document(IDDocument, NomDocument, TypeDocument, LienDocument, dateAjout, bail);

            // Définit si le document est archivé ou non à partir des données récupérées
            doc.setArchiverON(curseur.getString("ArchiverON").equals("O"));

            return doc;  // Retourne l'objet Document créé
        } catch (SQLException e) {
            e.printStackTrace();  // Affiche l'erreur si une exception survient lors de la création du document
            return null;  // Retourne null si une exception est lancée
        }
    }
}
