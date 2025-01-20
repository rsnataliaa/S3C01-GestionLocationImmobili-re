package daoTests;

import modele.Logement;
import modele.Bien;
import modele.Batiment;
import modele.dao.*;
import modele.dao.requetes.RequeteSelectBatimentById;
import modele.dao.requetes.RequeteSelectBienById;
import org.junit.jupiter.api.*;

import java.util.List;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;

import modele.dao.requetes.RequeteSelectLogementById;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestDaoLogement {

    private static Bien bien1;
    private static Bien bien2;
    private static Bien bien3;
    private static Batiment batiment1;
    private static Batiment batiment2;

    private static DaoBatiment daoBatiment;
    private static DaoBien daoBien;
    private static DaoLogement daoLogement;

    @BeforeAll
    public static void setUp() {
        // Initialisation des DAO's
        daoLogement = new DaoLogement();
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
    public void createMultipleLogements() {
        // Création des Logements
        Logement logement1 = new Logement(bien1, 3);
        Logement logement2 = new Logement(bien2, 1);
        Logement logement3 = new Logement(bien3, 4);

        // Insertion dans la BD
        assertDoesNotThrow(() -> daoLogement.create(logement1));
        assertDoesNotThrow(() -> daoLogement.create(logement2));
        assertDoesNotThrow(() -> daoLogement.create(logement3));

        // Vérification que les Logements ont bien été insérés
        Logement retrieved1 = assertDoesNotThrow(() -> daoLogement.findById(new RequeteSelectLogementById(), "BI1"));
        Logement retrieved2 = assertDoesNotThrow(() -> daoLogement.findById(new RequeteSelectLogementById(), "BI2"));
        Logement retrieved3 = assertDoesNotThrow(() -> daoLogement.findById(new RequeteSelectLogementById(), "BI3"));

        assertNotNull(retrieved1);
        assertNotNull(retrieved2);
        assertNotNull(retrieved3);

        // Vérification des données
        assertEquals(logement1, retrieved1);
        assertEquals(logement2, retrieved2);
        assertEquals(logement3, retrieved3);
    }

    @Test
    @Order(2)
    public void testFindAllLogements() {
        List<Logement> Logements = assertDoesNotThrow(() -> daoLogement.findAll());
        assertNotNull(Logements);
        assertTrue(Logements.size() >= 3);
    }

    @Test
    @Order(3)
    public void testUpdateLogement() {
        Logement updatedLogement = new Logement(bien1, 3);

        // Mise à jour du Logement ayant l'ID "BI3"
        assertDoesNotThrow(() -> daoLogement.update(updatedLogement));

        // Vérification de la mise à jour
        Logement retrieved = assertDoesNotThrow(() -> daoLogement.findById(new RequeteSelectLogementById(), "BI1"));
        assertNotNull(retrieved);
        assertEquals(updatedLogement, retrieved);
    }

    @Test
    @Order(4)
    public void testDeleteLogement() {
        // Création du Logement à supprimer
        Bien bienTestlogementToDelete = new Bien("BI6", "8520", 40.0f, "Disponible", "rez-de-chaussé", batiment2, "BI2");
        Logement logementToDelete = new Logement(bienTestlogementToDelete, 2);

        // Insertion dans la BD
        try {
            daoBien.create(bienTestlogementToDelete);
            daoLogement.create(logementToDelete);
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Suppression du bien
        assertDoesNotThrow(() -> daoLogement.delete(logementToDelete));
        assertDoesNotThrow(() -> daoBien.delete(bienTestlogementToDelete));

        // Vérification de la suppression
        try {
            assertNull(daoLogement.findById(new RequeteSelectLogementById(), "BI6"));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @AfterAll
    public static void tearDown() {
        // Nettoyage des données du test
        try {
            // Suppression des Logements créés
            Logement logement1 = daoLogement.findById(new RequeteSelectLogementById(), "BI1");
            Logement logement2 = daoLogement.findById(new RequeteSelectLogementById(), "BI2");
            Logement logement3 = daoLogement.findById(new RequeteSelectLogementById(), "BI3");

            if (logement1 != null) {
                daoLogement.delete(logement1);
            }
            if (logement2 != null) {
                daoLogement.delete(logement2);
            }
            if (logement3 != null) {
                daoLogement.delete(logement3);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        try {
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
