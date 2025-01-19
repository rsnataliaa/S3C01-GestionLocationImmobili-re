package daoTests;

import modele.*;
import modele.dao.*;
import modele.dao.requetes.*;
import org.junit.jupiter.api.*;

import java.util.List;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestDaoLocation {

    private static Bien bien1;
    private static Bien bien2;

    private static Batiment batiment1;
    private static Batiment batiment2;

    private static Bail bail1;
    private static Bail bail2;
    private static Bail bail3;

    private static Locataire locataire1;
    private static Locataire locataire2;
    private static Locataire locataire3;

    private static DaoBatiment daoBatiment;
    private static DaoBien daoBien;
    private static DaoLocation daoLocation;
    private static DaoBail daoBail;
    private static DaoLocataire daoLocataire;

    @BeforeAll
    public static void setUp() {
        // Initialisation des DAO's
        daoLocation = new DaoLocation();
        daoBatiment = new DaoBatiment();
        daoBien = new DaoBien();
        daoBail = new DaoBail();
        daoLocataire = new DaoLocataire();

        // Création des objets nécessaires aux tests
        batiment1 = new Batiment("B1", "10 rue des Lilas", "31000", "Toulouse", "2020-01-01");
        batiment2 = new Batiment("B2", "20 avenue des Fleurs", "33000", "Bordeaux", "2020-02-01");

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

        bien1 = new Bien("BI1", "007", 15.0f, "Disponible", "rez-de-chaussé", batiment1, null);
        bien2 = new Bien("BI2", "7410", 11.85f, "EnRenovation", "Étage -1", batiment1, "BI1");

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

        bail1 = new Bail("BA1", 445.0f, 445.0f, 1, "2025-01-01", 50.0f, bien1);
        bail2 = new Bail("BA2", 525.0f, 500.0f, 5, "2024-12-01", 75.0f, bien2);
        bail3 = new Bail("BA3", 300.0f, 300.0f, 102, "2024-09-01", 500.f, bien2);

        try {
            if (daoBail.findById(new RequeteSelectBailById(), "BA1") == null) {
                daoBail.create(bail1);
            }
            if (daoBail.findById(new RequeteSelectBailById(), "BA2") == null) {
                daoBail.create(bail2);
            }
            if (daoBail.findById(new RequeteSelectBailById(), "BA3") == null) {
                daoBail.create(bail3);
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
        locataire3 = new Locataire("L3", "WXCVBN", "Wxcvbn", "999 rue des Abricots",
                "82000", "Montauban", "2004-01-01", "+33600000001", "wxcvbn@gmail.com",
                "Montauban", "A");

        try {
            if (daoLocataire.findById(new RequeteSelectLocataireById(), "L1") == null) {
                daoLocataire.create(locataire1);
            }
            if (daoLocataire.findById(new RequeteSelectLocataireById(), "L2") == null) {
                daoLocataire.create(locataire2);
            }
            if (daoLocataire.findById(new RequeteSelectLocataireById(), "L3") == null) {
                daoLocataire.create(locataire3);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Test
    @Order(1)
    public void createMultipleLocations() {
        // Création des Locations
        Location location1 = new Location(bail1, "2028-01-01", "2027-01-01", 100F, locataire1);
        Location location2 = new Location(bail2, "2028-01-01", "2027-01-01", 100F, locataire2);


        // Insertion dans la BD
        assertDoesNotThrow(() -> daoLocation.create(location1));
        assertDoesNotThrow(() -> daoLocation.create(location2));

        // Vérification que les Locations ont bien été insérés
        Location retrieved1 = assertDoesNotThrow(() -> daoLocation.findById(new RequeteSelectLocationById(), "BA1"));
        Location retrieved2 = assertDoesNotThrow(() -> daoLocation.findById(new RequeteSelectLocationById(), "BA2"));

        assertNotNull(retrieved1);
        assertNotNull(retrieved2);

        assertEquals(location1, retrieved1);
        assertEquals(location2, retrieved2);
    }

    @Test
    @Order(2)
    public void testFindAllLocations() {
        List<Location> locations = assertDoesNotThrow(() -> daoLocation.findAll());
        assertNotNull(locations);
        assertTrue(locations.size() >= 2);
    }

    @Test
    @Order(3)
    public void testUpdateLocation() {
        Location updatedLocation = new Location(bail1, "2028-01-01", "2027-02-01", 2F, locataire1);

        assertDoesNotThrow(() -> daoLocation.update(updatedLocation));

        Location retrieved = assertDoesNotThrow(() -> daoLocation.findById(new RequeteSelectLocationById(), "BA1"));
        assertNotNull(retrieved);
        assertEquals(updatedLocation, retrieved);
    }

    @Test
    @Order(4)
    public void testDeleteLocation() {
        Location locationasup = new Location(bail3, "2030-01-01", "2027-01-01", 100F, locataire3);

        // Insertion dans la BD
        try {
            daoLocation.create(locationasup);
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Suppression du bien
        assertDoesNotThrow(() -> daoLocation.delete(locationasup));

        // Vérification de la suppression
        try {
            assertNull(daoLocation.findById(new RequeteSelectLocationById(), "BA3"));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @AfterAll
    public static void tearDown() {
        // Nettoyage des données du test
        try {
            // Suppression des Locations créés
            Location location1 = daoLocation.findById(new RequeteSelectLocationById(), "BA1");
            Location location2 = daoLocation.findById(new RequeteSelectLocationById(), "BA2");
            Location location3 = daoLocation.findById(new RequeteSelectLocationById(), "BA3");

            if (location3 != null) {
                daoLocation.delete(location3);
            }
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
            if (locataire3 != null) {
                daoLocataire.delete(locataire3);
            }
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
            if (bail3 != null) {
                daoBail.delete(bail3);
            }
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
