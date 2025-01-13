package daoTests;


import modele.FactureTravaux;
import modele.Devis;
import modele.Bien;
import modele.Batiment;
import modele.dao.*;
import modele.dao.requetes.RequeteSelectBatimentById;
import modele.dao.requetes.RequeteSelectBienById;
import modele.dao.requetes.RequeteSelectDevisById;
import org.junit.jupiter.api.*;
import modele.dao.requetes.RequeteSelectFactureTravauxById;

import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestDaoFactureTravaux {

    private static DaoFactureTravaux daoFactureTravaux;
    private static DaoDevis daoDevis;
    private static DaoBien daoBien;
    private static DaoBatiment daoBatiment;

    private static Devis devis1;
    private static Devis devis2;
    private static Devis devis3;
    private static Bien bien1;
    private static Bien bien2;
    private static Batiment batiment1;
    private static Batiment batiment2;

    @BeforeAll
    public static void setUp() {
        // Initialisation des DAO
        daoFactureTravaux = new DaoFactureTravaux();
        daoDevis = new DaoDevis();
        daoBien = new DaoBien();
        daoBatiment = new DaoBatiment();


        // Création et ajout des objets nécessaires à la création d'une ChargeLocation
        batiment1 = new Batiment("B1", "10 rue des Lilas", "31000", "Toulouse", "2004-01-01");
        batiment2 = new Batiment("B2", "20 avenue des Fleurs", "33000", "Bordeaux", "2004-02-01");

        try {
            if (daoBatiment.findById(new RequeteSelectBatimentById(), "B1") == null) {
                daoBatiment.create(batiment1);
            }
            if (daoBatiment.findById(new RequeteSelectBatimentById(), "B2") == null) {
                daoBatiment.create(batiment2);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        bien1 = new Bien("BI1", "1234", 100.5f, "Disponible", "1er étage", batiment1, null);
        bien2 = new Bien("BI2", "5678", 75.0f, "Loué", "Rez-de-chaussée", batiment2, null);

        try {
            if (daoBien.findById(new RequeteSelectBienById(), "BI1") == null) {
                daoBien.create(bien1);
            }
            if (daoBien.findById(new RequeteSelectBienById(), "BI2") == null) {
                daoBien.create(bien2);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        devis1 = new Devis("D1", "IUT", 1249.99f, "2023-01-15", "Installation d'un ascenseur dans le batiment B1 (10 rue des Lilas)");
        devis2 = new Devis("D2", "Orange Business", 449.49f, "2025-01-01", "Installation de la fibre optique dans le batiment B2 (20 avenue des Fleurs)");
        devis3 = new Devis("D3", "Tests", 1.0f, "2024-12-01", "C'est pour les tests");

        try {
            if (daoDevis.findById(new RequeteSelectDevisById(), "D1") == null) {
                daoDevis.create(devis1);
            }
            if (daoDevis.findById(new RequeteSelectDevisById(), "D2") == null) {
                daoDevis.create(devis2);
            }
            if (daoDevis.findById(new RequeteSelectDevisById(), "D3") == null) {
                daoDevis.create(devis3);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Test
    @Order(1)
    public void testCreateMultipleFactureTravaux() {
        // Création des facturesTravaux
        FactureTravaux factureTravaux1 = new FactureTravaux("FT1", 1299.99f, "Installation d'un équipement", 1083.33f, 0.0f, "2025-01-01", devis1, bien1);
        FactureTravaux factureTravaux2 = new FactureTravaux("FT2", 449.99f, "Amélioration connectivité", 374.99f, 0.1f, "2025-01-01", devis2, bien2);
        FactureTravaux factureTravaux3 = new FactureTravaux("FT3", 115.0f, "Achat de fournitures", 109.52f, 0.0f, "2025-01-01", devis3, bien2);

        // Test de l'insertion dans la BD
        assertDoesNotThrow(() -> daoFactureTravaux.create(factureTravaux1));
        assertDoesNotThrow(() -> daoFactureTravaux.create(factureTravaux2));
        assertDoesNotThrow(() -> daoFactureTravaux.create(factureTravaux3));

        // Vérification que les facturesTravaux sont créées
        FactureTravaux retrieved1 = assertDoesNotThrow(() -> daoFactureTravaux.findById(new RequeteSelectFactureTravauxById(), "FT1"));
        FactureTravaux retrieved2 = assertDoesNotThrow(() -> daoFactureTravaux.findById(new RequeteSelectFactureTravauxById(), "FT2"));
        FactureTravaux retrieved3 = assertDoesNotThrow(() -> daoFactureTravaux.findById(new RequeteSelectFactureTravauxById(), "FT3"));

        assertNotNull(retrieved1);
        assertNotNull(retrieved2);
        assertNotNull(retrieved3);

        // Test des ID's identiques
        assertEquals(retrieved1.getNumFacture(), factureTravaux1.getNumFacture());
        assertEquals(retrieved2.getNumFacture(), factureTravaux2.getNumFacture());
        assertEquals(retrieved3.getNumFacture(), factureTravaux3.getNumFacture());

        // Test des montants identiques
        assertEquals(retrieved1.getMontantFacture(), factureTravaux1.getMontantFacture());
        assertEquals(retrieved2.getMontantFacture(), factureTravaux2.getMontantFacture());
        assertEquals(retrieved3.getMontantFacture(), factureTravaux3.getMontantFacture());

        // Test des devis identiques
        assertEquals(retrieved1.getDevis().getNumDevis(), factureTravaux1.getDevis().getNumDevis());
        assertEquals(retrieved2.getDevis().getNumDevis(), factureTravaux2.getDevis().getNumDevis());
        assertEquals(retrieved3.getDevis().getNumDevis(), factureTravaux3.getDevis().getNumDevis());

        // Test des natures de travaux identiques
        assertEquals(retrieved1.getNatureTravaux(), factureTravaux1.getNatureTravaux());
        assertEquals(retrieved2.getNatureTravaux(), factureTravaux2.getNatureTravaux());
        assertEquals(retrieved3.getNatureTravaux(), factureTravaux3.getNatureTravaux());

        // Test dates de paiement identiques
        assertEquals(factureTravaux1.getDatePaiement(), retrieved1.getDatePaiement());
        assertEquals(factureTravaux2.getDatePaiement(), retrieved2.getDatePaiement());
        assertEquals(factureTravaux3.getDatePaiement(), retrieved3.getDatePaiement());

        // Test des montants non déductibles
        assertEquals(factureTravaux1.getMontantNonDeductible(), retrieved1.getMontantNonDeductible());
        assertEquals(factureTravaux2.getMontantNonDeductible(), retrieved2.getMontantNonDeductible());
        assertEquals(factureTravaux3.getMontantNonDeductible(), retrieved3.getMontantNonDeductible());
    }

    @Test
    @Order(2)
    public void testFindAllFactureTravaux() {
        List<FactureTravaux> factureTravauxListe = assertDoesNotThrow(() -> daoFactureTravaux.findAll());
        assertNotNull(factureTravauxListe);
        assertTrue(factureTravauxListe.size() >= 3);
    }

    @Test
    @Order(3)
    public void testUpdateFactureTravaux() {
        FactureTravaux updatedFactureTravaux = new FactureTravaux("FT3", 119.9f, "Installation d'un équipement", 114.19f, 0.0f, "2024-12-31", devis1, bien1);

        // Mise à jour dans la BD de la FactureTravaux
        assertDoesNotThrow(() -> daoFactureTravaux.update(updatedFactureTravaux));

        // Vérification de la mise à jour
        FactureTravaux retrieved = assertDoesNotThrow(() -> daoFactureTravaux.findById(new RequeteSelectFactureTravauxById(), "FT3"));
        assertNotNull(retrieved);
        assertEquals(retrieved.getNumFacture(), updatedFactureTravaux.getNumFacture());
        assertEquals(retrieved.getMontantFacture(), updatedFactureTravaux.getMontantFacture());
        assertEquals(retrieved.getDatePaiement(), updatedFactureTravaux.getDatePaiement());
        assertEquals(retrieved.getNatureTravaux(), updatedFactureTravaux.getNatureTravaux());
        assertEquals(retrieved.getEntreprise(), updatedFactureTravaux.getEntreprise());
        assertEquals(retrieved.getMontantNonDeductible(), updatedFactureTravaux.getMontantNonDeductible());
    }

    @Test
    @Order(4)
    public void testDeleteFactureTravaux() {
        FactureTravaux factureTravauxToDelete = new FactureTravaux("FT4", 49.9f, "Test", 49.9f, 0.0f, "2025-01-01", devis2, bien2);

        // Ajout dans la BD
        try {
            if (daoFactureTravaux.findById(new RequeteSelectFactureTravauxById(), "FT4") == null) {
                daoFactureTravaux.create(factureTravauxToDelete);
            }
            System.out.println("Insertion OK !");
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Suppression de la factureTravaux à supprimer
        assertDoesNotThrow(() -> daoFactureTravaux.delete(factureTravauxToDelete));

        // Vérification de la suppression
        try {
            assertNull(daoFactureTravaux.findById(new RequeteSelectFactureTravauxById(), "FT4"));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @AfterAll
    public static void tearDown() {
        // Suppression des données créées lors des tests
        try {
            FactureTravaux factureTravaux1 = daoFactureTravaux.findById(new RequeteSelectFactureTravauxById(), "FT1");
            FactureTravaux factureTravaux2 = daoFactureTravaux.findById(new RequeteSelectFactureTravauxById(), "FT2");
            FactureTravaux factureTravaux3 = daoFactureTravaux.findById(new RequeteSelectFactureTravauxById(), "FT3");
            FactureTravaux factureTravaux4 = daoFactureTravaux.findById(new RequeteSelectFactureTravauxById(), "FT4");

            if (factureTravaux1 != null) {
                daoFactureTravaux.delete(factureTravaux1);
            }
            if (factureTravaux2 != null) {
                daoFactureTravaux.delete(factureTravaux2);
            }
            if (factureTravaux3 != null) {
                daoFactureTravaux.delete(factureTravaux3);
            }
            if (factureTravaux4 != null) {
                daoFactureTravaux.delete(factureTravaux4);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        try {
            if (bien2 != null) {
                daoBien.delete(bien2);
            }
            if (bien1 != null) {
                daoBien.delete(bien1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        try {
            if (devis1 != null) {
                daoDevis.delete(devis1);
            }
            if (devis2 != null) {
                daoDevis.delete(devis2);
            }
            if (devis3 != null) {
                daoDevis.delete(devis3);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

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
    }
}
