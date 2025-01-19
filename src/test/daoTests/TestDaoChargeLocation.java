package daoTests;


import modele.*;
import modele.dao.*;
import modele.dao.requetes.*;
import org.junit.jupiter.api.*;

import java.sql.SQLException;
import java.util.List;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestDaoChargeLocation {

    private static DaoChargeLocation daoChargeLocation;
    private static DaoChargeBatiment daoChargeBatiment;
    private static DaoBatiment daoBatiment;
    private static DaoBail daoBail;
    private static DaoBien daoBien;
    private static DaoChargeElecBatiment daoChargeElecBatiment;
    private static DaoCompteurEauBatiment daoCompteurEauBatiment;
    private static DaoLocataire daoLocataire;
    private static DaoLocation daoLocation;
    private static DaoProvision daoProvision;

    private static Batiment batiment1;
    private static Batiment batiment2;

    private static ChargeBatiment chargeBatiment1;
    private static ChargeBatiment chargeBatiment2;

    private static Bien bien1;
    private static Bien bien2;

    private static Bail bail1;
    private static Bail bail2;

    private static ChargeElecBatiment chargeElecBatiment1;
    private static ChargeElecBatiment chargeElecBatiment2;

    private static CompteurEauBatiment compteurEauBatiment1;
    private static CompteurEauBatiment compteurEauBatiment2;

    private static Locataire locataire1;
    private static Locataire locataire2;

    private static Location location1;
    private static Location location2;

    private static Provision provision1;
    private static Provision provision2;

    @BeforeAll
    public static void setUp() {
        // Initialisation des objets DAO
        daoChargeLocation = new DaoChargeLocation();
        daoChargeBatiment = new DaoChargeBatiment();
        daoChargeElecBatiment = new DaoChargeElecBatiment();
        daoCompteurEauBatiment = new DaoCompteurEauBatiment();
        daoBatiment = new DaoBatiment();
        daoLocation = new DaoLocation();
        daoLocataire = new DaoLocataire();
        daoBail = new DaoBail();
        daoBien = new DaoBien();
        daoProvision = new DaoProvision();

        // Création et ajout des objets nécessaires à la création d'une ChargeLocation
        batiment1 = new Batiment("B1", "10 rue des Lilas", "31000", "Toulouse", "2004-01-01");
        batiment2 = new Batiment("B2", "20 avenue des Fleurs", "33000", "Bordeaux", "2004-02-01");

        try {
            if (daoBatiment.findById(new RequeteSelectBatimentById(), batiment1.getIDBatiment()) == null) {
                batiment1.setBatActifON(true);
                daoBatiment.create(batiment1);
            }
            if (daoBatiment.findById(new RequeteSelectBatimentById(), batiment2.getIDBatiment()) == null) {
                batiment2.setBatActifON(true);
                daoBatiment.create(batiment2);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        chargeBatiment1 = new ChargeBatiment("CH001", "2025", 12, 5000, 190.75f,
                12.5f, 4, batiment1);
        chargeBatiment2 = new ChargeBatiment("CH002", "2024", 1, 2470, 57.45f,
                7.0f, 2, batiment2);

        try {
            if (daoChargeBatiment.findById(new RequeteSelectChargeBatimentById(), chargeBatiment1.getIDChargeBatiment()) == null) {
                chargeBatiment1.setCBActifON(true);
                daoChargeBatiment.create(chargeBatiment1);
            }
            if (daoChargeBatiment.findById(new RequeteSelectChargeBatimentById(), chargeBatiment2.getIDChargeBatiment()) == null) {
                chargeBatiment2.setCBActifON(true);
                daoChargeBatiment.create(chargeBatiment2);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        bien1 = new Bien("BI1", "1234", 120.0f, "Disponible", "3ème étage", batiment1, null);
        bien2 = new Bien("BI2", "5678", 75.0f, "Loué", "Rez-de-chaussée", batiment2, null);

        try {
            if (daoBien.findById(new RequeteSelectBienById(), bien1.getIDBien()) == null) {
                daoBien.create(bien1);
            }
            if (daoBien.findById(new RequeteSelectBienById(), bien2.getIDBien()) == null) {
                daoBien.create(bien2);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        bail1 = new Bail("BA1", 445.0f, 445.0f, 1, "2023-01-01", 50.0f, bien1);
        bail2 = new Bail("BA2", 525.0f, 500.0f, 5, "2023-12-01", 75.0f, bien2);

        try {
            if (daoBail.findById(new RequeteSelectBailById(), bail1.getIDContrat()) == null) {
                daoBail.create(bail1);
            }
            if (daoBail.findById(new RequeteSelectBailById(), bail2.getIDContrat()) == null) {
                daoBail.create(bail2);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        chargeElecBatiment1 = new ChargeElecBatiment("CHEB1", "Janvier", 4500.0f, chargeBatiment1);
        chargeElecBatiment2 = new ChargeElecBatiment("CHEB2", "Mars", 2780.78f, chargeBatiment2);

        try {
            if (daoChargeElecBatiment.findById(new RequeteSelectChargeElecBatimentById(), "CHEB1") == null) {
                daoChargeElecBatiment.create(chargeElecBatiment1);
            }
            if (daoChargeElecBatiment.findById(new RequeteSelectChargeElecBatimentById(), "CHEB2") == null) {
                daoChargeElecBatiment.create(chargeElecBatiment2);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        compteurEauBatiment1 = new CompteurEauBatiment("CEB1", 1, 150.0f, 88.08f, "2022-04-12", null, chargeBatiment1);
        compteurEauBatiment2 = new CompteurEauBatiment("CEB2", 2, 217.45f, 97.42f, "2022-09-15", "CEB1", chargeBatiment1);


        try {
            if (daoCompteurEauBatiment.findById(new RequeteSelectCompteurEauBatimentById(), "CEB1") == null) {
                daoCompteurEauBatiment.create(compteurEauBatiment1);
            }
            if (daoCompteurEauBatiment.findById(new RequeteSelectCompteurEauBatimentById(), "CEB2") == null) {
                daoCompteurEauBatiment.create(compteurEauBatiment2);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        locataire1 = new Locataire("L1", "AZERTY", "Azerty", "10 chemin de la salade Ponsan",
                "31400", "Toulouse", "2000-01-01", "+33600000000", "azerty@gmail.com",
                "Toulouse", "H");
        locataire2 = new Locataire("L2", "QSDFGH", "Qsdfgh", "1 avenue de Paris",
                "75140", "Paris", "1999-01-01", "+33700000000", "qsdfgh@gmail.com",
                "Paris", "F");

        try {
            if (daoLocataire.findById(new RequeteSelectLocataireById(), "L1") == null) {
                daoLocataire.create(locataire1);
            }
            if (daoLocataire.findById(new RequeteSelectLocataireById(), "L2") == null) {
                daoLocataire.create(locataire2);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        location1 = new Location(bail1, "2028-01-01", "2024-01-01", 100F, locataire1);
        location2 = new Location(bail2, "2028-01-01", "2024-01-01", 100F, locataire2);

        try {
            if (daoLocation.findById(new RequeteSelectLocationById(), "BA1") == null) {
                daoLocation.create(location1);
            }
            if (daoLocation.findById(new RequeteSelectLocationById(), "BA2") == null) {
                daoLocation.create(location2);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        provision1 = new Provision("P1", 100F, "2024-07-01", "2027-12-20", bail1);
        provision2 = new Provision("P2", 100F, "2024-07-01", "2027-12-20", bail2);

        try {
            if (daoProvision.findById(new RequeteSelectProvisionById(), "P1") == null) {
                daoProvision.create(provision1);
            }
            if (daoProvision.findById(new RequeteSelectProvisionById(), "P2") == null) {
                daoProvision.create(provision2);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Test
    @Order(1)
    public void testCreateMultipleChargeLocation() {

        ChargeLocation chargeLocation1 = new ChargeLocation("CHL1", "2025-01-01", 0, 1254, 1185, bail1, chargeBatiment1);
        ChargeLocation chargeLocation2 = new ChargeLocation("CHL2", "2024-07-15", 6, 4582, 3785, bail2, chargeBatiment2);
        ChargeLocation chargeLocation3 = new ChargeLocation("CHL3", "2024-12-01", 1, 123, 0, bail2, chargeBatiment2);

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
        assertTrue(retrieved1.equals(chargeLocation1));
        assertTrue(retrieved2.equals(chargeLocation2));
        assertTrue(retrieved3.equals(chargeLocation3));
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
        ChargeLocation updatedCHLocation = new ChargeLocation("CHL1", "2025-01-02", 1, 1254, 1185, bail1, chargeBatiment1);

        // Mise à jour dans la BD de l'assurance ayant l'ID "CHL1"
        assertDoesNotThrow(() -> daoChargeLocation.update(updatedCHLocation));

        // Vérification de la mise à jour
        ChargeLocation retrieved = assertDoesNotThrow(() -> daoChargeLocation.findById(new RequeteSelectChargeLocationById(), "CHL1"));
        assertNotNull(retrieved);
        assertEquals(retrieved, updatedCHLocation);

    }

    @Test
    @Order(4)
    public void testDeleteChargeLocation() {
        ChargeLocation chargeLocationToDelete = new ChargeLocation("CHL4", "2025-01-02", 1, 4955, 4651, bail2, chargeBatiment2);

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
        try {
            ChargeLocation chargeLocation1 = daoChargeLocation.findById(new RequeteSelectChargeLocationById(), "CHL1");
            ChargeLocation chargeLocation2 = daoChargeLocation.findById(new RequeteSelectChargeLocationById(), "CHL2");
            ChargeLocation chargeLocation3 = daoChargeLocation.findById(new RequeteSelectChargeLocationById(), "CHL3");
            ChargeLocation chargeLocation4 = daoChargeLocation.findById(new RequeteSelectChargeLocationById(), "CHL4");

            if (chargeLocation1 != null) {
                daoChargeLocation.delete(chargeLocation1);
            }
            if (chargeLocation2 != null) {
                daoChargeLocation.delete(chargeLocation2);
            }
            if (chargeLocation3 != null) {
                daoChargeLocation.delete(chargeLocation3);
            }
            if (chargeLocation4 != null) {
                daoChargeLocation.delete(chargeLocation4);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        try {
            if (chargeElecBatiment2 != null) {
                daoChargeElecBatiment.delete(chargeElecBatiment2);
            }
            if (chargeElecBatiment1 != null) {
                daoChargeElecBatiment.delete(chargeElecBatiment1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        try {
            if (compteurEauBatiment2 != null) {
                daoCompteurEauBatiment.delete(compteurEauBatiment2);
            }
            if (compteurEauBatiment1 != null) {
                daoCompteurEauBatiment.delete(compteurEauBatiment1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        try {
            if (location2 != null) {
                daoLocation.delete(location2);
            }
            if (location1 != null) {
                daoLocation.delete(location1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        try {
            if (locataire2 != null) {
                daoLocataire.delete(locataire2);
            }
            if (locataire1 != null) {
                daoLocataire.delete(locataire1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        try {
            if (provision2 != null) {
                daoProvision.delete(provision2);
            }
            if (provision1 != null) {
                daoProvision.delete(provision1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        try {
            if (bail2 != null) {
                daoBail.delete(bail2);
            }
            if (bail1 != null) {
                daoBail.delete(bail1);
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
            if (chargeBatiment2 != null) {
                daoChargeBatiment.delete(chargeBatiment2);
            }
            if (chargeBatiment1 != null) {
                daoChargeBatiment.delete(chargeBatiment1);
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
