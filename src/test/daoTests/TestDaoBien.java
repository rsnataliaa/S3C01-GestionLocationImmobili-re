package daoTests;

import modele.Batiment;
import modele.Bien;
import modele.dao.DaoBatiment;
import modele.dao.DaoBien;
import modele.dao.requetes.RequeteSelectBatimentById;
import org.junit.jupiter.api.*;

import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

import modele.dao.requetes.RequeteSelectBienById;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestDaoBien {

    private static DaoBien daoBien;
    private static DaoBatiment daoBatiment;
    private static Batiment batiment1;
    private static Batiment batiment2;

    @BeforeAll
    public static void setUp() {
        // Initialisation de l'objet DAO
        daoBien = new DaoBien();
        daoBatiment = new DaoBatiment();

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
    }

    @Test
    @Order(1)
    public void testCreateMultipleBiens() {
        // Création des biens
        Bien bien1 = new Bien("BI1", "1234", 100.5f, "Disponible", "1er étage", batiment1, null);
        Bien bien2 = new Bien("BI2", "5678", 75.0f, "Loué", "Rez-de-chaussée", batiment2, null);
        Bien bien3 = new Bien("BI3", "91011", 50.0f, "Disponible", "2ème étage", batiment1, null);

        // Insertion dans la BD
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

        // Vérification que les numéros fiscaux sont identiques
        assertEquals(bien1.getNumeroFiscal(), retrieved1.getNumeroFiscal());
        assertEquals(bien2.getNumeroFiscal(), retrieved2.getNumeroFiscal());
        assertEquals(bien3.getNumeroFiscal(), retrieved3.getNumeroFiscal());

        // Vérification que les surfaces sont identiques
        assertEquals(bien1.getSurface(), retrieved1.getSurface());
        assertEquals(bien2.getSurface(), retrieved2.getSurface());
        assertEquals(bien3.getSurface(), retrieved3.getSurface());

        // Vérification des compléments d'adresses
        assertEquals(bien1.getComplementAdresse(), retrieved1.getComplementAdresse());
        assertEquals(bien2.getComplementAdresse(), retrieved2.getComplementAdresse());
        assertEquals(bien3.getComplementAdresse(), retrieved3.getComplementAdresse());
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
        Bien updatedBien = new Bien("BI1", "1234", 120.0f, "Disponible", "3ème étage, bâtiment 1", batiment1, null);

        // Mise à jour du bien ayant l'ID "BI1"
        assertDoesNotThrow(() -> daoBien.update(updatedBien));

        // Vérification de la mise à jour
        Bien retrieved = assertDoesNotThrow(() -> daoBien.findById(new RequeteSelectBienById(), "BI1"));
        assertEquals(updatedBien.getStatutBien(), retrieved.getStatutBien());
        assertEquals(updatedBien.getSurface(), retrieved.getSurface());
        assertEquals(updatedBien.getNumeroFiscal(), retrieved.getNumeroFiscal());
        assertEquals(updatedBien.getComplementAdresse(), retrieved.getComplementAdresse());
    }

    @Test
    @Order(4)
    public void testDeleteBien() {
        // Création du bien à supprimer
        Bien bienToDelete = new Bien("BI1", "1234", 120.0f, "Disponible", "3ème étage", batiment1, null);

        // Suppression du bien
        assertDoesNotThrow(() -> daoBien.delete(bienToDelete));

        // Vérification que le bien est supprimé
        try {
            assertNull(daoBien.findById(new RequeteSelectBienById(), "BI1"));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @AfterAll
    public static void tearDown() {
        // Nettoyage des données créées dans les tests
        try {
            // Suppression des biens créés
            Bien bien1 = daoBien.findById(new RequeteSelectBienById(), "BI1");
            Bien bien2 = daoBien.findById(new RequeteSelectBienById(), "BI2");
            Bien bien3 = daoBien.findById(new RequeteSelectBienById(), "BI3");

            if (bien1 != null) {
                daoBien.delete(bien1);
            }
            if (bien2 != null) {
                daoBien.delete(bien2);
            }
            if (bien3 != null) {
                daoBien.delete(bien3);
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
