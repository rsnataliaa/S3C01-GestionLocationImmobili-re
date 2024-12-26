package tests.dao;

import modele.Batiment;
import modele.Bien;
import modele.dao.DaoBien;
import org.junit.jupiter.api.*;

import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import modele.dao.requetes.RequeteSelectBienById;
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestDaoBien {

    private static DaoBien daoBien;

    @BeforeAll
    public static void setUp() {
        // Initialisation de l'objet DAO
        daoBien = new DaoBien();
    }

    @Test
    @Order(1)
    public void testCreateMultipleBiens() {
        Batiment batiment1 = new Batiment("B1", "10 rue des Lilas", "31000", "Toulouse", "2024-01-01");
        Batiment batiment2 = new Batiment("B2", "20 avenue des Fleurs", "33000", "Bordeaux", "2024-02-01");

        Bien bien1 = new Bien("BI1", "1234", 100.5f, "Disponible", "1er étage", batiment1, "");
        Bien bien2 = new Bien("BI2", "5678", 75.0f, "Loué", "Rez-de-chaussée", batiment2, "");
        Bien bien3 = new Bien("BI3", "91011", 50.0f, "Disponible", "2ème étage", batiment1, "");

        assertDoesNotThrow(() -> daoBien.create(bien1));
        assertDoesNotThrow(() -> daoBien.create(bien2));
        assertDoesNotThrow(() -> daoBien.create(bien3));

        // Vérification que les biens sont créés
        Bien retrieved1 = assertDoesNotThrow(() -> daoBien.findById(new RequeteSelectBienById(), "BI1"));
        Bien retrieved2 = assertDoesNotThrow(() -> daoBien.findById(new RequeteSelectBienById(), "BI2"));
        Bien retrieved3 = assertDoesNotThrow(() -> daoBien.findById(new RequeteSelectBienById(), "BI3"));

        assertNotNull(retrieved1);
        assertNotNull(retrieved2);
        assertNotNull(retrieved3);

        assertEquals("1234", retrieved1.getNumeroFiscal());
        assertEquals("5678", retrieved2.getNumeroFiscal());
        assertEquals("91011", retrieved3.getNumeroFiscal());
    }

    @Test
    @Order(2)
    public void testFindAllBiens() {
        List<Bien> biens = assertDoesNotThrow(() -> daoBien.findAll());
        assertNotNull(biens);
        assertTrue(biens.size() >= 3); // Vérifie qu'au moins 3 biens existent
    }

    @Test
    @Order(3)
    public void testUpdateBien() {
        Batiment batimentUpdated = new Batiment("B1", "40 rue des Tulipes", "31000", "Toulouse", "2024-01-01");
        Bien updatedBien = new Bien("BI1", "1234", 120.0f, "Réservé", "3ème étage", batimentUpdated, null);

        assertDoesNotThrow(() -> daoBien.update(updatedBien));

        // Vérification de la mise à jour
        Bien retrieved = assertDoesNotThrow(() -> daoBien.findById(new RequeteSelectBienById(), "BI1"));
        assertEquals("Réservé", retrieved.getStatutBien());
        assertEquals(120.0f, retrieved.getSurface());
    }

    @Test
    @Order(4)
    public void testDeleteBien() {
        Bien bienToDelete = new Bien("BI1", "1234", 120.0f, "Réservé", "3ème étage", null, null);

        assertDoesNotThrow(() -> daoBien.delete(bienToDelete));

        // Vérification que le bien est supprimé
        try {
            assertEquals(daoBien.findById(new RequeteSelectBienById(), "BI1"), null);
            daoBien.create(bienToDelete);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @AfterAll
    public static void tearDown() {
        // Nettoyage des données
        assertDoesNotThrow(() -> daoBien.delete(new Bien("BI1", "", 0, "", "", null, null)));
        assertDoesNotThrow(() -> daoBien.delete(new Bien("BI2", "", 0, "", "", null, null)));
        assertDoesNotThrow(() -> daoBien.delete(new Bien("BI3", "", 0, "", "", null, null)));
    }
}
