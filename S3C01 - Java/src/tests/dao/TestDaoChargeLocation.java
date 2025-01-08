package tests.dao;

import modele.ChargeLocation;
import modele.ChargeBatiment;
import modele.Batiment;
import modele.Bail;
import modele.Bien;
import modele.dao.*;
import org.junit.jupiter.api.*;
import modele.dao.requetes.RequeteSelectChargeLocationById;

import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestDaoChargeLocation {

    private static DaoChargeLocation daoChargeLocation;
    private static DaoChargeBatiment daoChargeBatiment;
    private static DaoBatiment daoBatiment;
    private static DaoBail daoBail;
    private static DaoBien daoBien;

    private static Batiment batiment1;
    private static Batiment batiment2;
    private static ChargeBatiment chargeBatiment1;
    private static ChargeBatiment chargeBatiment2;
    private static Bien bien1;
    private static Bien bien2;
    private static Bail bail1;
    private static Bail bail2;

    @BeforeAll
    public static void setUp() {
        // Initialisation des objets DAO
        daoChargeLocation = new DaoChargeLocation();
        daoChargeBatiment = new DaoChargeBatiment();
        daoBatiment = new DaoBatiment();
        daoBail = new DaoBail();
        daoBien = new DaoBien();

        // Création et ajout des objets nécessaires à la création d'une ChargeLocation
        batiment1 = new Batiment("B1", "10 rue des Lilas", "31000", "Toulouse", "2004-01-01");
        batiment2 = new Batiment("B2", "20 avenue des Fleurs", "33000", "Bordeaux", "2004-02-01");

        try {
            daoBatiment.create(batiment1);
            daoBatiment.create(batiment2);
        } catch (SQLException e) {
            e.printStackTrace();
        }

        chargeBatiment1 = new ChargeBatiment("CH001", "2025", "Mensuelle", 5000, 190.75f,
                12.5f, "Trimestrielle", "EnAttente", batiment1);
        chargeBatiment2 = new ChargeBatiment("CH002", "2024", "Annuelle", 2470, 57.45f,
                7.0f, "Semestrielle", "Terminee", batiment2);

        try {
            daoChargeBatiment.create(chargeBatiment1);
            daoChargeBatiment.create(chargeBatiment2);
        } catch (SQLException e) {
            e.printStackTrace();
        }

        bien1 = new Bien("BI1", "1234", 120.0f, "Disponible", "3ème étage", batiment1, null);
        bien2 = new Bien("BI2", "5678", 75.0f, "Loué", "Rez-de-chaussée", batiment2, null);

        try {
            daoBien.create(bien1);
            daoBien.create(bien2);
        } catch (SQLException e) {
            e.printStackTrace();
        }

        bail1 = new Bail("BA1", 445.0f, 445.0f, 1, "2025-01-01", 50.0f, "Loué", bien1);
        bail2 = new Bail("BA2", 525.0f, 500.0f, 5, "2024-12-01", 75.0f, "Loué", bien2);

        try {
            daoBail.create(bail1);
            daoBail.create(bail2);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Test
    @Order(1)
    public void testCreateMultipleChargeLocation() {

        ChargeLocation chargeLocation1 = new ChargeLocation("CHL1", "2025-01-01", 0, 1254, 1185, "EnAttente", bail1, chargeBatiment1);
        ChargeLocation chargeLocation2 = new ChargeLocation("CHL2", "2024-07-01", 6, 4582, 3785, "Terminee", bail2, chargeBatiment2);
        ChargeLocation chargeLocation3 = new ChargeLocation("CHL3", "2024-12-01", 1, 123, 0, "EnAttente", bail2, chargeBatiment2);

        // Test de l'insertion dans la BD
        assertDoesNotThrow(() -> daoChargeLocation.create(chargeLocation1));
        assertDoesNotThrow(() -> daoChargeLocation.create(chargeLocation2));
        assertDoesNotThrow(() -> daoChargeLocation.create(chargeLocation3));

        // Vérification que les ChargesLocation sont créées
        ChargeLocation retrieved1 = assertDoesNotThrow(() -> daoChargeLocation.findById(new RequeteSelectChargeLocationById(), "CHL1"));
        ChargeLocation retrieved2 = assertDoesNotThrow(() -> daoChargeLocation.findById(new RequeteSelectChargeLocationById(), "CHL2"));
        ChargeLocation retrieved3 = assertDoesNotThrow(() -> daoChargeLocation.findById(new RequeteSelectChargeLocationById(), "CHL3"));

        assertNotNull(retrieved1);
        assertNotNull(retrieved2);
        assertNotNull(retrieved3);

        // Test des ID's identiques
        assertEquals(retrieved1.getIDChargeLocation(), chargeLocation1.getIDChargeLocation());
        assertEquals(retrieved2.getIDChargeLocation(), chargeLocation2.getIDChargeLocation());
        assertEquals(retrieved3.getIDChargeLocation(), chargeLocation3.getIDChargeLocation());

        // Test des dates de charges
        assertEquals(retrieved1.getDateCharge(), chargeLocation1.getDateCharge());
        assertEquals(retrieved2.getDateCharge(), chargeLocation2.getDateCharge());
        assertEquals(retrieved3.getDateCharge(), chargeLocation3.getDateCharge());

        // Test des nbMois
        assertEquals(retrieved1.getNBMoisOccupation(), chargeLocation1.getNBMoisOccupation());
        assertEquals(retrieved2.getNBMoisOccupation(), chargeLocation2.getNBMoisOccupation());
        assertEquals(retrieved3.getNBMoisOccupation(), chargeLocation3.getNBMoisOccupation());

        // Test des anciens et nouveaux indices
        assertEquals(retrieved1.getAncienIndice(), chargeLocation1.getAncienIndice());
        assertEquals(retrieved2.getAncienIndice(), chargeLocation2.getAncienIndice());
        assertEquals(retrieved3.getAncienIndice(), chargeLocation3.getAncienIndice());

        assertEquals(retrieved1.getNouvelIndice(), chargeLocation1.getNouvelIndice());
        assertEquals(retrieved2.getNouvelIndice(), chargeLocation2.getNouvelIndice());
        assertEquals(retrieved3.getNouvelIndice(), chargeLocation3.getNouvelIndice());

        // Vérification des status
        assertEquals(retrieved1.getStatutRegularisation(), chargeLocation1.getStatutRegularisation());
        assertEquals(retrieved2.getStatutRegularisation(), chargeLocation2.getStatutRegularisation());
        assertEquals(retrieved3.getStatutRegularisation(), chargeLocation3.getStatutRegularisation());
    }

    @Test
    @Order(2)
    public void testFindAllChargeLocation() {
        List<ChargeLocation> chargesLocations = assertDoesNotThrow(() -> daoChargeLocation.findAll());
        assertNotNull(chargesLocations);
        assertTrue(chargesLocations.size() >= 3); // Vérifie qu'au moins les 3 chargesLocations créés existent
    }

    @Test
    @Order(3)
    public void testUpdateChargeLocation() {
        ChargeLocation updatedCHLocation = new ChargeLocation("CHL1", "2025-01-02", 1, 1254, 1185, "Terminee", bail1, chargeBatiment1);

        // Mise à jour dans la BD de l'assurance ayant l'ID "CHL1"
        assertDoesNotThrow(() -> daoChargeLocation.update(updatedCHLocation));

        // Vérification de la mise à jour
        ChargeLocation retrieved = assertDoesNotThrow(() -> daoChargeLocation.findById(new RequeteSelectChargeLocationById(), "CHL1"));
        assertNotNull(retrieved);
        assertEquals(retrieved.getIDChargeLocation(), updatedCHLocation.getIDChargeLocation());
        assertEquals(retrieved.getDateCharge(), updatedCHLocation.getDateCharge());
        assertEquals(retrieved.getNBMoisOccupation(), updatedCHLocation.getNBMoisOccupation());
        assertEquals(retrieved.getAncienIndice(), updatedCHLocation.getAncienIndice());
        assertEquals(retrieved.getNouvelIndice(), updatedCHLocation.getNouvelIndice());
        assertEquals(retrieved.getStatutRegularisation(), updatedCHLocation.getStatutRegularisation());
    }

    @Test
    @Order(4)
    public void testDeleteChargeLocation() {
        ChargeLocation chargeLocationToDelete = new ChargeLocation("CHL4", "2025-01-02", 1, 4955, 4651, "EnAttente", bail2, chargeBatiment1);

        // Ajout dans la BD
        try {
            daoChargeLocation.create(chargeLocationToDelete);
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Suppression de la ChargeLocation à supprimer
        assertDoesNotThrow(() -> daoChargeLocation.delete(chargeLocationToDelete));

        // Vérification de la suppression
        try {
            assertNull(daoChargeLocation.findById(new RequeteSelectChargeLocationById(), "CHL4"));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @AfterAll
    public static void tearDown() {
        // Suppression des ChargeLocations créés lors des tests
        try {
            ChargeLocation chargeLocation1 = daoChargeLocation.findById(new RequeteSelectChargeLocationById(), "CHL1");
            ChargeLocation chargeLocation2 = daoChargeLocation.findById(new RequeteSelectChargeLocationById(), "CHL2");
            ChargeLocation chargeLocation3 = daoChargeLocation.findById(new RequeteSelectChargeLocationById(), "CHL3");

            if (chargeLocation1 != null) {
                daoChargeLocation.delete(chargeLocation1);
            }
            if (chargeLocation2 != null) {
                daoChargeLocation.delete(chargeLocation2);
            }
            if (chargeLocation3 != null) {
                daoChargeLocation.delete(chargeLocation3);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        try {
            if (bail1 != null) {
                daoBail.delete(bail1);
            }
            if (bail2 != null) {
                daoBail.delete(bail2);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        try {
            if (chargeBatiment1 != null) {
                daoChargeBatiment.delete(chargeBatiment1);
            }
            if (chargeBatiment2 != null) {
                daoChargeBatiment.delete(chargeBatiment2);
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
