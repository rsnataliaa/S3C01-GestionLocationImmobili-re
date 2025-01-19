package daoTests;

import modele.Batiment;
import modele.dao.DaoBatiment;
import org.junit.jupiter.api.*;

import java.sql.SQLException;
import java.util.List;
import modele.dao.requetes.RequeteSelectBatimentById;
import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestDaoBatiment {

    private static DaoBatiment daoBatiment;

    @BeforeAll
    public static void setUp() {
        // Initialisation de l'objet DAO
        daoBatiment = new DaoBatiment();
    }

    @Test
    @Order(1)
    public void testCreateMultipleBatiments() {
        Batiment batiment1 = new Batiment("B1", "10 rue des Lilas", "31000", "Toulouse", "2024-01-01");
        batiment1.setBatActifON(true);
        Batiment batiment2 = new Batiment("B2", "20 avenue des Fleurs", "33000", "Bordeaux", "2024-02-01");
        batiment2.setBatActifON(true);
        Batiment batiment3 = new Batiment("B3", "30 boulevard des Roses", "75000", "Paris", "2024-03-01");
        batiment3.setBatActifON(true);

        assertDoesNotThrow(() -> daoBatiment.create(batiment1));
        assertDoesNotThrow(() -> daoBatiment.create(batiment2));
        assertDoesNotThrow(() -> daoBatiment.create(batiment3));

        // Vérification que les bâtiments sont créés
        Batiment retrieved1 = assertDoesNotThrow(() -> daoBatiment.findById(new RequeteSelectBatimentById(), "B1"));
        Batiment retrieved2 = assertDoesNotThrow(() -> daoBatiment.findById(new RequeteSelectBatimentById(), "B2"));
        Batiment retrieved3 = assertDoesNotThrow(() -> daoBatiment.findById(new RequeteSelectBatimentById(), "B3"));

        assertNotNull(retrieved1);
        assertNotNull(retrieved2);
        assertNotNull(retrieved3);

        assertEquals(retrieved1, batiment1);
        assertEquals(retrieved2, batiment2);
        assertEquals(retrieved3, batiment3);
    }

    @Test
    @Order(2)
    public void testFindAllBatiments() {
        List<Batiment> batiments = assertDoesNotThrow(() -> daoBatiment.findAll());
        assertNotNull(batiments);
        assertTrue(batiments.size() >= 3); // Vérifie qu'au moins 3 bâtiments existent
    }

    @Test
    @Order(3)
    public void testUpdateBatiment() {
        Batiment updatedBatiment = new Batiment("B1", "40 rue des Tulipes", "31000", "Toulouse", "2024-01-01");

        assertDoesNotThrow(() -> daoBatiment.update(updatedBatiment));

        // Vérification de la mise à jour
        Batiment retrieved = assertDoesNotThrow(() -> daoBatiment.findById(new RequeteSelectBatimentById(), "B1"));
        assertEquals("40 rue des Tulipes", retrieved.getAdresse());
    }

    @Test
    @Order(4)
    public void testDeleteBatiment() {
        Batiment batimentToDelete = new Batiment("B1", "40 rue des Tulipes", "31000", "Toulouse", "2024-01-01");

        assertDoesNotThrow(() -> daoBatiment.delete(batimentToDelete));

        // Vérification que le bâtiment est supprimé
        try {
            assertEquals(daoBatiment.findById(new RequeteSelectBatimentById(), "B1"), null );
            daoBatiment.create(batimentToDelete);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @AfterAll
    public static void tearDown() {
        // Nettoyage des données créées dans les tests
        try {
            // Suppression des bâtiments créés
            Batiment batiment1 = daoBatiment.findById(new RequeteSelectBatimentById(), "B1");
            Batiment batiment2 = daoBatiment.findById(new RequeteSelectBatimentById(), "B2");
            Batiment batiment3 = daoBatiment.findById(new RequeteSelectBatimentById(), "B3");

            if (batiment1 != null) {
                daoBatiment.delete(batiment1);
            }
            if (batiment2 != null) {
                daoBatiment.delete(batiment2);
            }
            if (batiment3 != null) {
                daoBatiment.delete(batiment3);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
