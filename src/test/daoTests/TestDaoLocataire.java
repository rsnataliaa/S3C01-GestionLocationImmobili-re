package daoTests;

import modele.Locataire;
import modele.dao.DaoLocataire;
import org.junit.jupiter.api.*;

import java.util.List;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;

import modele.dao.requetes.RequeteSelectLocataireById;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestDaoLocataire {

    private static DaoLocataire daoLocataire;

    @BeforeAll
    public static void setUp() {
        daoLocataire = new DaoLocataire();
    }

    @Test
    @Order(1)
    public void createMultipleLocataire() {
        // Création des locataires
        Locataire locataire1 = new Locataire("L1", "AZERTY", "Azerty", "10 chemin de la salade Ponsan",
                "31400", "Toulouse", "2000-01-01", "+33600000000", "azerty@gmail.com",
                "Toulouse", "H");
        Locataire locataire2 = new Locataire("L2", "QSDFGH", "Qsdfgh", "1 avenue de Paris",
                "75140", "Paris", "1999-01-01", "+33700000000", "qsdfgh@gmail.com",
                "Paris", "F");
        Locataire locataire3 = new Locataire("L3", "WXCVBN", "Wxcvbn", "999 rue des Abricots",
                "82000", "Montauban", "2004-01-01", "+33600000001", "wxcvbn@gmail.com",
                "Montauban", "A");

        // Insertion dans la BD
        assertDoesNotThrow(() -> daoLocataire.create(locataire1));
        assertDoesNotThrow(() -> daoLocataire.create(locataire2));
        assertDoesNotThrow(() -> daoLocataire.create(locataire3));

        // Vérification que les données ont bien été insérées
        Locataire retrieved1 = assertDoesNotThrow(() -> daoLocataire.findById(new RequeteSelectLocataireById(), "L1"));
        Locataire retrieved2 = assertDoesNotThrow(() -> daoLocataire.findById(new RequeteSelectLocataireById(), "L2"));
        Locataire retrieved3 = assertDoesNotThrow(() -> daoLocataire.findById(new RequeteSelectLocataireById(), "L3"));

        assertNotNull(retrieved1);
        assertNotNull(retrieved2);
        assertNotNull(retrieved3);

        // Vérification des données
        assertTrue(locataire1.equals(retrieved1));
        assertTrue(locataire2.equals(retrieved2));
        assertTrue(locataire3.equals(retrieved3));
    }

    @Test
    @Order(2)
    public void testFindAllLocataire() {
        List<Locataire> locataires = assertDoesNotThrow(() -> daoLocataire.findAll());
        assertNotNull(locataires);
        assertTrue(locataires.size() >= 3);
    }

    @Test
    @Order(3)
    public void testUpdateLocataire() {
        Locataire updatedLocataire = new Locataire("L1", "AZERTY", "Azerty", "10 chemin de la salade Ponsan",
                "31400", "Toulouse", "2002-01-01", "+33510101010", "azerty@outlook.com",
                "Tours", "F");

        // Mise à jour dans la BD
        assertDoesNotThrow(() -> daoLocataire.update(updatedLocataire));

        // Vérification de la mise à jour
        Locataire retrieved = assertDoesNotThrow(() -> daoLocataire.findById(new RequeteSelectLocataireById(), "L1"));
        assertNotNull(retrieved);
        assertEquals(updatedLocataire, retrieved);
    }

    @Test
    @Order(4)
    public void testDeleteLocataire() {
        // Création du locataire à supprimer
        Locataire locataireToDelete = new Locataire("L4", "AQWZSX", "Aqwzsx", "Une adresse de Bordeaux",
                "33000", "Bordeaux", "2000-01-01", "+33600000050", "aqwzsx@orange.fr",
                "Arcachon", "H");

        // Insertion dans la BD
        try {
            if (daoLocataire.findById(new RequeteSelectLocataireById(), "L4") == null) {
                daoLocataire.create(locataireToDelete);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Suppression du locataire à supprimer
        assertDoesNotThrow(() -> daoLocataire.delete(locataireToDelete));

        // Vérification de la suppression
        try {
            assertNull(daoLocataire.findById(new RequeteSelectLocataireById(), "L4"));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @AfterAll
    public static void tearDown() {
        // Nettoyage des données du test
        try {
            // Suppression des locataires
            Locataire locataire1 = daoLocataire.findById(new RequeteSelectLocataireById(), "L1");
            Locataire locataire2 = daoLocataire.findById(new RequeteSelectLocataireById(), "L2");
            Locataire locataire3 = daoLocataire.findById(new RequeteSelectLocataireById(), "L3");
            Locataire locataire4 = daoLocataire.findById(new RequeteSelectLocataireById(), "L4");

            if (locataire1 != null) {
                daoLocataire.delete(locataire1);
            }
            if (locataire2 != null) {
                daoLocataire.delete(locataire2);
            }
            if (locataire3 != null) {
                daoLocataire.delete(locataire3);
            }
            if (locataire4 != null) {
                daoLocataire.delete(locataire4);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
