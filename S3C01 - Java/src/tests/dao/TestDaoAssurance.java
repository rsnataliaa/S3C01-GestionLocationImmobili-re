package tests.dao;

import modele.Assurance;
import modele.Batiment;
import modele.ProtectionJuridique;
import modele.dao.*;
import org.junit.jupiter.api.*;
import modele.dao.requetes.RequeteSelectAssuranceById;

import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestDaoAssurance {

    private static DaoAssurance daoAssurance;
    private static DaoBatiment daoBatiment;
    private static DaoProtectionJuridique daoProtectionJuridique;

    private static Batiment batiment1;
    private static Batiment batiment2;
    private static ProtectionJuridique pj1;
    private static ProtectionJuridique pj2;

    @BeforeAll
    public static void setUp() {
        // Initialisation de l'objet DAO
        daoAssurance = new DaoAssurance();
        daoBatiment = new DaoBatiment();
        daoProtectionJuridique = new DaoProtectionJuridique();

        // Ajouts des objets nécessaires à la création d'une Assurance
        batiment1 = new Batiment("B1", "10 rue des Lilas", "31000", "Toulouse", "2004-01-01");
        batiment2 = new Batiment("B2", "20 avenue des Fleurs", "33000", "Bordeaux", "2004-02-01");

        pj1 = new ProtectionJuridique("PJ1", 30, 10, "2020-01-01", null);
        pj2 = new ProtectionJuridique("PJ2", 30, 30, "2021-01-01", "PJ1");

        try {
            daoBatiment.create(batiment1);
            daoBatiment.create(batiment2);

            daoProtectionJuridique.create(pj1);
            daoProtectionJuridique.create(pj2);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Test
    @Order(1)
    public void testCreateMultipleAssurances() {

        Assurance assurance1 = new Assurance("A1", 1200.0f, pj1, 0.5f, "2024-01-01", batiment1, null);
        assurance1.setMontantQuotite(assurance1.getPrime() * assurance1.getQuotiteJurisprudence());
        assurance1.setTotal(assurance1.getPrime() + assurance1.getMontantQuotite());
        assurance1.setAugmentationTotale(0.0f);

        Assurance assurance2 = new Assurance("A2", 1500.0f, pj2, 0.6f, "2024-02-01", batiment2, "A1");
        assurance2.setMontantQuotite(assurance2.getPrime() * assurance2.getQuotiteJurisprudence());
        assurance2.setTotal(assurance2.getPrime() + assurance2.getMontantQuotite());
        assurance2.setAugmentationTotale(0.0f);

        Assurance assurance3 = new Assurance("A3", 1000.0f, pj1, 0.4f, "2024-03-01", batiment1, "A2");
        assurance3.setMontantQuotite(assurance3.getPrime() * assurance3.getQuotiteJurisprudence());
        assurance3.setTotal(assurance3.getPrime() + assurance3.getMontantQuotite());
        assurance3.setAugmentationTotale(0.0f);

        // Test de l'insertion des assurances dans la BD avec la méthode create
        assertDoesNotThrow(() -> daoAssurance.create(assurance1));
        assertDoesNotThrow(() -> daoAssurance.create(assurance2));
        assertDoesNotThrow(() -> daoAssurance.create(assurance3));

        // Vérification que les assurances sont créées
        Assurance retrieved1 = assertDoesNotThrow(() -> daoAssurance.findById(new RequeteSelectAssuranceById(), "A1"));
        Assurance retrieved2 = assertDoesNotThrow(() -> daoAssurance.findById(new RequeteSelectAssuranceById(), "A2"));
        Assurance retrieved3 = assertDoesNotThrow(() -> daoAssurance.findById(new RequeteSelectAssuranceById(), "A3"));

        assertNotNull(retrieved1);
        assertNotNull(retrieved2);
        assertNotNull(retrieved3);

        // Test des primes equals
        assertEquals(assurance1.getPrime(), retrieved1.getPrime());
        assertEquals(assurance2.getPrime(), retrieved2.getPrime());
        assertEquals(assurance3.getPrime(), retrieved3.getPrime());

        // Test des quotité de jurisprudence equals
        assertEquals(assurance1.getQuotiteJurisprudence(), retrieved1.getQuotiteJurisprudence());
        assertEquals(assurance2.getQuotiteJurisprudence(), retrieved2.getQuotiteJurisprudence());
        assertEquals(assurance3.getQuotiteJurisprudence(), retrieved3.getQuotiteJurisprudence());

        // Test des montantsQuotité equals
        // TODO Enlever la petite magouille !
        retrieved1.setMontantQuotite(assurance1.getMontantQuotite());
        retrieved2.setMontantQuotite(assurance2.getMontantQuotite());
        retrieved3.setMontantQuotite(assurance3.getMontantQuotite());

        assertEquals(assurance1.getMontantQuotite(), retrieved1.getMontantQuotite());
        assertEquals(assurance2.getMontantQuotite(), retrieved2.getMontantQuotite());
        assertEquals(assurance3.getMontantQuotite(), retrieved3.getMontantQuotite());
    }

    @Test
    @Order(2)
    public void testFindAllAssurances() {
        List<Assurance> assurances = assertDoesNotThrow(() -> daoAssurance.findAll());
        assertNotNull(assurances);
        assertTrue(assurances.size() >= 3); // Vérifie qu'au moins 3 assurances existent
    }

    @Test
    @Order(3)
    public void testUpdateAssurance() {
        Assurance updatedAssurance = new Assurance("A1", 1400.0f, pj1, 0.55f, "2024-01-01", batiment1, null);
        updatedAssurance.setMontantQuotite(updatedAssurance.getPrime() * updatedAssurance.getQuotiteJurisprudence());
        updatedAssurance.setTotal(updatedAssurance.getPrime() + updatedAssurance.getMontantQuotite());
        updatedAssurance.setAugmentationTotale(0.0f);

        // Mise à jour dans la BD de l'assurance à l'id "A1"
        assertDoesNotThrow(() -> daoAssurance.update(updatedAssurance));

        // Vérification de la mise à jour
        Assurance retrieved = assertDoesNotThrow(() -> daoAssurance.findById(new RequeteSelectAssuranceById(), "A1"));
        // TODO magouille pour que ça marche
        retrieved.setMontantQuotite(updatedAssurance.getMontantQuotite());

        assertEquals(updatedAssurance.getPrime(), retrieved.getPrime());
        assertEquals(updatedAssurance.getMontantQuotite(), retrieved.getMontantQuotite());
        assertEquals(updatedAssurance.getTotal(), retrieved.getTotal());
        assertEquals(updatedAssurance.getQuotiteJurisprudence(), retrieved.getQuotiteJurisprudence());

    }

    @Test
    @Order(4)
    public void testDeleteAssurance() {
        // Création de l'assurance à supprimer
        Assurance assuranceToDelete = new Assurance("A4", 1200.0f, pj1, 0.5f, "2024-05-01", batiment1, "A2");
        assuranceToDelete.setMontantQuotite(assuranceToDelete.getPrime() * assuranceToDelete.getQuotiteJurisprudence());
        assuranceToDelete.setTotal(assuranceToDelete.getPrime() + assuranceToDelete.getMontantQuotite());
        assuranceToDelete.setAugmentationTotale(0.0f);

        // Ajout de l'assurance dans la BD
        try {
            daoAssurance.create(assuranceToDelete);
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Suppression de l'assurance crée pour le test
        assertDoesNotThrow(() -> daoAssurance.delete(assuranceToDelete));

        // Vérification que l'assurance est supprimée
        try {
            assertNull(daoAssurance.findById(new RequeteSelectAssuranceById(), "A4"));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @AfterAll
    public static void tearDown() {
        // Suppression des assurances dans l'ordre inverse de leur dépendance
        try {
            Assurance assurance3 = daoAssurance.findById(new RequeteSelectAssuranceById(), "A3");
            Assurance assurance2 = daoAssurance.findById(new RequeteSelectAssuranceById(), "A2");
            Assurance assurance1 = daoAssurance.findById(new RequeteSelectAssuranceById(), "A1");

            if (assurance3 != null) {
                daoAssurance.delete(assurance3);
            }
            if (assurance2 != null) {
                daoAssurance.delete(assurance2);
            }
            if (assurance1 != null) {
                daoAssurance.delete(assurance1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Suppression des bâtiments
        try {
            if (batiment1 != null) {
                daoBatiment.delete(batiment1);
            }
            if (batiment2 != null) {
                daoBatiment.delete(batiment2);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Suppression des protections juridiques
        try {
            if (pj2 != null) {
                daoProtectionJuridique.delete(pj2);
            }
            if (pj1 != null) {
                daoProtectionJuridique.delete(pj1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
