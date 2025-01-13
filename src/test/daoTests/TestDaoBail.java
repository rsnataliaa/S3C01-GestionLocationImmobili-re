package daoTests;

import modele.Bail;
import modele.Batiment;
import modele.Bien;
import modele.dao.*;
import modele.dao.requetes.RequeteSelectBatimentById;
import modele.dao.requetes.RequeteSelectBienById;
import org.junit.jupiter.api.*;


import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

import modele.dao.requetes.RequeteSelectBailById;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestDaoBail {

    private static DaoBail daoBail;
    private static DaoBien daoBien;
    private static DaoBatiment daoBatiment;

    private static Bien bien1;
    private static Bien bien2;

    private static Batiment batiment1;
    private static Batiment batiment2;

    @BeforeAll
    public static void setUp() {
        // Initialisation des DAOs
        daoBail = new DaoBail();
        daoBien = new DaoBien();
        daoBatiment = new DaoBatiment();

        // Ajout des objets necessaries à la création d'un bail
        batiment1 = new Batiment("B1", "10 rue des Lilas", "31000", "Toulouse", "2024-01-01");
        batiment2 = new Batiment("B2", "20 avenue des Fleurs", "33000", "Bordeaux", "2024-02-01");

        try {
            if (daoBatiment.findById(new RequeteSelectBatimentById(), "B1") == null)  {
                daoBatiment.create(batiment1);
            }
            if (daoBatiment.findById(new RequeteSelectBatimentById(), "B2") == null)  {
                daoBatiment.create(batiment2);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        bien1 = new Bien("BI1", "1234", 120.0f, "Disponible", "3ème étage", batiment1, null);
        bien2 = new Bien("BI2", "5678", 75.0f, "Loué", "Rez-de-chaussée", batiment2, null);

        try {
            if (daoBien.findById(new RequeteSelectBienById(), "BI1") == null)  {
                daoBien.create(bien1);
            }
            if (daoBien.findById(new RequeteSelectBienById(), "BI2") == null)  {
                daoBien.create(bien2);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Test
    @Order(1)
    public void testCreateMultipleBaux() {
        // Création des baux
        Bail bail1 = new Bail("BA1", 445.0f, 445.0f, 1, "2025-01-01", 50.0f, "Loué", bien1);
        Bail bail2 = new Bail("BA2", 525.0f, 500.0f, 5, "2024-12-01", 75.0f, "Loué", bien2);
        Bail bail3 = new Bail("BA3", 300.0f, 300.0f, 102, "2024-09-01", 500.f, "Disponible", bien2);

        // Insertion dans la BD
        assertDoesNotThrow(() -> daoBail.create(bail1));
        assertDoesNotThrow(() -> daoBail.create(bail2));
        assertDoesNotThrow(() -> daoBail.create(bail3));

        // Vérification que les biens sont créés
        Bail retrieved1 = assertDoesNotThrow(() -> daoBail.findById(new RequeteSelectBailById(), "BA1"));
        Bail retrieved2 = assertDoesNotThrow(() -> daoBail.findById(new RequeteSelectBailById(), "BA2"));
        Bail retrieved3 = assertDoesNotThrow(() -> daoBail.findById(new RequeteSelectBailById(), "BA3"));

        assertNotNull(retrieved1);
        assertNotNull(retrieved2);
        assertNotNull(retrieved3);

        // Vérification que les ID's sont identiques
        assertEquals(retrieved1.getIDContrat(), bail1.getIDContrat());
        assertEquals(retrieved2.getIDContrat(), bail2.getIDContrat());
        assertEquals(retrieved3.getIDContrat(), bail3.getIDContrat());

        // Vérification que les biens sont identiques
        assertEquals(retrieved1.getBien().getIDBien(), bail1.getBien().getIDBien());
        assertEquals(retrieved2.getBien().getIDBien(), bail2.getBien().getIDBien());
        assertEquals(retrieved3.getBien().getIDBien(), bail2.getBien().getIDBien());

        // Vérification que les cautions sont identiques
        assertEquals(retrieved1.getCaution(), bail1.getCaution());
        assertEquals(retrieved2.getCaution(), bail2.getCaution());
        assertEquals(retrieved3.getCaution(), bail3.getCaution());

        // Vérification que les status sont identiques
        assertEquals(retrieved1.getStatutBail(), bail1.getStatutBail());
        assertEquals(retrieved2.getStatutBail(), bail2.getStatutBail());
        assertEquals(retrieved3.getStatutBail(), bail3.getStatutBail());

        // Vérification que les dates de signatures sont identiques
        assertEquals(retrieved1.getDateSignatureBail(), bail1.getDateSignatureBail());
        assertEquals(retrieved2.getDateSignatureBail(), bail2.getDateSignatureBail());
        assertEquals(retrieved3.getDateSignatureBail(), bail3.getDateSignatureBail());

        // Vérification que les loyers sont identiques
        assertEquals(retrieved1.getLoyerTTC(), bail1.getLoyerTTC());
        assertEquals(retrieved2.getLoyerTTC(), bail2.getLoyerTTC());
        assertEquals(retrieved3.getLoyerTTC(), bail3.getLoyerTTC());
    }

    @Test
    @Order(2)
    public void testFindAllBails() {
        List<Bail> bails = assertDoesNotThrow(() -> daoBail.findAll());
        assertNotNull(bails);
        assertTrue(bails.size() >= 3); // Vérifie qu'au moins 3 bails existent
    }

    @Test
    @Order(3)
    public void testUpdateBail() {
        Bail updatedBail = new Bail("BA1", 445.0f, 405.0f, 100, "2025-01-01", 50.0f, "Loué", bien1);

        // Mise à jour du bail ayant l'ID "BA1"
        assertDoesNotThrow(() -> daoBail.update(updatedBail));

        // Vérification de la mise à jour
        Bail retrieved = assertDoesNotThrow(() -> daoBail.findById(new RequeteSelectBailById(), "BA1"));
        assertEquals(retrieved.getIDContrat(), updatedBail.getIDContrat());
        assertEquals(retrieved.getDateSignatureBail(), updatedBail.getDateSignatureBail());
        assertEquals(retrieved.getStatutBail(), updatedBail.getStatutBail());
        assertEquals(retrieved.getCaution(), updatedBail.getCaution());
        assertEquals(retrieved.getLoyerTTC(), updatedBail.getLoyerTTC());
        assertEquals(retrieved.getBien().getIDBien(), updatedBail.getBien().getIDBien());
    }

    @Test
    @Order(4)
    public void testDeleteBail() {
        // Création du bail à supprimer
        Bail bailToDelete = new Bail("BA4", 150.0f, 100.0f, 156, "2025-01-01", 100.0f, "Libre", bien1);

        // Ajout du bail dans la BD
        try {
            if (daoBail.findById(new RequeteSelectBailById(), "BA4") == null)  {
                daoBail.create(bailToDelete);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Suppression du bail
        assertDoesNotThrow(() -> daoBail.delete(bailToDelete));

        // Vérification que le bail est supprimé
        try {
            assertNull(daoBail.findById(new RequeteSelectBailById(), "BA4"));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @AfterAll
    public static void tearDown() {
        // Nettoyage des données créées dans les tests
        try {
            // Suppression des baux créés
            Bail bail1 = daoBail.findById(new RequeteSelectBailById(), "BA1");
            Bail bail2 = daoBail.findById(new RequeteSelectBailById(), "BA2");
            Bail bail3 = daoBail.findById(new RequeteSelectBailById(), "BA3");
            Bail bail4 = daoBail.findById(new RequeteSelectBailById(), "BA4");

            if (bail1 != null) {
                daoBail.delete(bail1);
            }
            if (bail2 != null) {
                daoBail.delete(bail2);
            }
            if (bail3 != null) {
                daoBail.delete(bail3);
            }
            if (bail4 != null) {
                daoBail.delete(bail4);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        try {
            if (bien1 != null) {
                daoBien.delete(bien1);
            }
            if (bien2 != null) {
                daoBien.delete(bien2);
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
