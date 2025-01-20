package daoTests;

import modele.Garage;
import modele.Bien;
import modele.Batiment;
import modele.dao.*;
import modele.dao.requetes.RequeteSelectBatimentById;
import modele.dao.requetes.RequeteSelectBienById;
import org.junit.jupiter.api.*;

import java.util.List;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;

import modele.dao.requetes.RequeteSelectGarageById;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestDaoGarage {

    private static Bien bien1;
    private static Bien bien2;
    private static Bien bien3;
    private static Batiment batiment1;
    private static Batiment batiment2;

    private static DaoBatiment daoBatiment;
    private static DaoBien daoBien;
    private static DaoGarage daoGarage;

    @BeforeAll
    public static void setUp() {
        // Initialisation des DAO's
        daoGarage = new DaoGarage();
        daoBatiment = new DaoBatiment();
        daoBien = new DaoBien();

        // Création des objets nécessaires aux tests
        batiment1 = new Batiment("B1", "10 rue des Lilas", "31000", "Toulouse", "2024-01-01");
        batiment2 = new Batiment("B2", "20 avenue des Fleurs", "33000", "Bordeaux", "2024-02-01");

        try {
            if (daoBatiment.findById(new RequeteSelectBatimentById(), "B1") == null) {
                batiment1.setBatActifON(true);
                daoBatiment.create(batiment1);
            }
            if (daoBatiment.findById(new RequeteSelectBatimentById(), "B2") == null) {
                batiment2.setBatActifON(true);
                daoBatiment.create(batiment2);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        bien1 = new Bien("BI1", "007", 15.0f, "Disponible", "rez-de-chaussé", batiment1, null);
        bien2 = new Bien("BI2", "7410", 11.85f, "EnRenovation", "Étage -1", batiment1, "BI1");
        bien3 = new Bien("BI3", "9632", 25.12f, "Loué", "2e sous-sol", batiment2, null);

        try {
            if (daoBien.findById(new RequeteSelectBienById(), "BI1") == null) {
                daoBien.create(bien1);
            }
            if (daoBien.findById(new RequeteSelectBienById(), "BI2") == null) {
                daoBien.create(bien2);
            }
            if (daoBien.findById(new RequeteSelectBienById(), "BI3") == null) {
                daoBien.create(bien3);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Test
    @Order(1)
    public void createMultipleGarages() {
        // Création des garages
        Garage garage1 = new Garage(bien1, "Entrée garage par digicode");
        Garage garage2 = new Garage(bien2, "Rampe d'accès protégée par badge magnétique");
        Garage garage3 = new Garage(bien3, "Rampe d'accès par la résidence (badge nécessaire)");

        // Insertion dans la BD
        assertDoesNotThrow(() -> daoGarage.create(garage1));
        assertDoesNotThrow(() -> daoGarage.create(garage2));
        assertDoesNotThrow(() -> daoGarage.create(garage3));

        // Vérification que les garages ont bien été insérés
        Garage retrieved1 = assertDoesNotThrow(() -> daoGarage.findById(new RequeteSelectGarageById(), "BI1"));
        Garage retrieved2 = assertDoesNotThrow(() -> daoGarage.findById(new RequeteSelectGarageById(), "BI2"));
        Garage retrieved3 = assertDoesNotThrow(() -> daoGarage.findById(new RequeteSelectGarageById(), "BI3"));

        assertNotNull(retrieved1);
        assertNotNull(retrieved2);
        assertNotNull(retrieved3);

        // Vérification des données
        assertEquals(garage1.getIDBien(), retrieved1.getIDBien());
        assertEquals(garage2.getIDBien(), retrieved2.getIDBien());
        assertEquals(garage3.getIDBien(), retrieved3.getIDBien());

        assertEquals(garage1.getAcces(), retrieved1.getAcces());
        assertEquals(garage2.getAcces(), retrieved2.getAcces());
        assertEquals(garage3.getAcces(), retrieved3.getAcces());

        assertEquals(garage1.getSurface(), retrieved1.getSurface());
        assertEquals(garage2.getSurface(), retrieved2.getSurface());
        assertEquals(garage3.getSurface(), retrieved3.getSurface());

        assertEquals(garage1.getNumeroFiscal(), retrieved1.getNumeroFiscal());
        assertEquals(garage2.getNumeroFiscal(), retrieved2.getNumeroFiscal());
        assertEquals(garage3.getNumeroFiscal(), retrieved3.getNumeroFiscal());

        assertEquals(garage1.getStatutBien(), retrieved1.getStatutBien());
        assertEquals(garage2.getStatutBien(), retrieved2.getStatutBien());
        assertEquals(garage3.getStatutBien(), retrieved3.getStatutBien());

        assertEquals(garage1.getBatiment().getIDBatiment(), retrieved1.getBatiment().getIDBatiment());
        assertEquals(garage2.getBatiment().getIDBatiment(), retrieved2.getBatiment().getIDBatiment());
        assertEquals(garage3.getBatiment().getIDBatiment(), retrieved3.getBatiment().getIDBatiment());

        assertEquals(garage1.getComplementAdresse(), retrieved1.getComplementAdresse());
        assertEquals(garage2.getComplementAdresse(), retrieved2.getComplementAdresse());
        assertEquals(garage3.getComplementAdresse(), retrieved3.getComplementAdresse());
    }

    @Test
    @Order(2)
    public void testFindAllGarages() {
        List<Garage> garages = assertDoesNotThrow(() -> daoGarage.findAll());
        assertNotNull(garages);
        assertTrue(garages.size() >= 3);
    }

    @Test
    @Order(3)
    public void testUpdateGarage() {
        Garage updatedGarage = new Garage(bien1, "Entrée garage extérieur avec une clé");

        // Mise à jour du garage ayant l'ID "BI3"
        assertDoesNotThrow(() -> daoGarage.update(updatedGarage));

        // Vérification de la mise à jour
        Garage retrieved = assertDoesNotThrow(() -> daoGarage.findById(new RequeteSelectGarageById(), "BI1"));
        assertNotNull(retrieved);
        assertEquals(updatedGarage.getIDBien(), retrieved.getIDBien());
        assertEquals(updatedGarage.getAcces(), retrieved.getAcces());
        assertEquals(updatedGarage.getSurface(), retrieved.getSurface());
        assertEquals(updatedGarage.getStatutBien(), retrieved.getStatutBien());
        assertEquals(updatedGarage.getNumeroFiscal(), retrieved.getNumeroFiscal());
        assertEquals(updatedGarage.getComplementAdresse(), retrieved.getComplementAdresse());
    }

    @Test
    @Order(4)
    public void testDeleteGarage() {
        // Création du garage à supprimer
        Bien bienTestGarageToDelete = new Bien("BI6", "8520", 40.0f, "Disponible", "rez-de-chaussé", batiment2, "BI2");
        Garage garageToDelete = new Garage(bienTestGarageToDelete, "Entrée garage extérieur avec une clé");

        // Insertion dans la BD
        try {
            if (daoBien.findById(new RequeteSelectBienById(), "BI6") == null) {
                daoBien.create(bienTestGarageToDelete);
            }
            if (daoGarage.findById(new RequeteSelectGarageById(), "BI6") == null) {
                daoGarage.create(garageToDelete);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Suppression du bien
        assertDoesNotThrow(() -> daoGarage.delete(garageToDelete));
        assertDoesNotThrow(() -> daoBien.delete(bienTestGarageToDelete));

        // Vérification de la suppression
        try {
            assertNull(daoGarage.findById(new RequeteSelectGarageById(), "BI6"));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @AfterAll
    public static void tearDown() {
        // Nettoyage des données du test
        try {
            // Suppression des garages créés
            Garage garage1 = daoGarage.findById(new RequeteSelectGarageById(), "BI1");
            Garage garage2 = daoGarage.findById(new RequeteSelectGarageById(), "BI2");
            Garage garage3 = daoGarage.findById(new RequeteSelectGarageById(), "BI3");
            Garage garage4 = daoGarage.findById(new RequeteSelectGarageById(), "BI6");

            if (garage4 != null) {
                daoGarage.delete(garage4);
            }
            if (garage3 != null) {
                daoGarage.delete(garage3);
            }
            if (garage2 != null) {
                daoGarage.delete(garage2);
            }
            if (garage1 != null) {
                daoGarage.delete(garage1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        try {
            if (daoBien.findById(new RequeteSelectBienById(), "BI6") != null) {
                daoBien.delete(daoBien.findById(new RequeteSelectBienById(), "BI6"));
            }
            if (bien3 != null) {
                daoBien.delete(bien3);
            }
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
            if (batiment2 != null) {
                daoBatiment.delete(batiment2);
            }
            if (batiment1 != null) {
                daoBatiment.delete(batiment1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
