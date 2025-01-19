package daoTests;

import modele.ProtectionJuridique;
import modele.dao.DaoProtectionJuridique;
import org.junit.jupiter.api.*;

import java.util.List;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;

import modele.dao.requetes.RequeteSelectProtectionJuridiqueById;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestDaoProtectionJuridique {

    private static DaoProtectionJuridique daoProtectionJuridique;

    @BeforeAll
    public static void setUp() {
        daoProtectionJuridique = new DaoProtectionJuridique();
    }

    @Test
    @Order(1)
    public void createMultipleProtectionJuridique() {
        // Création des ProtectionJuridiques
        ProtectionJuridique pj1 = new ProtectionJuridique("PJ1", 30F, 10, "2020-01-01", null);
        ProtectionJuridique pj2 = new ProtectionJuridique("PJ2", 30F, 30, "2021-01-01", "PJ1");
        ProtectionJuridique pj3 = new ProtectionJuridique("PJ3", 30F, 30, "2021-01-01", "PJ2");
        // Insertion dans la BD
        assertDoesNotThrow(() -> daoProtectionJuridique.create(pj1));
        assertDoesNotThrow(() -> daoProtectionJuridique.create(pj2));
        assertDoesNotThrow(() -> daoProtectionJuridique.create(pj3));

        // Vérification que les données ont bien été insérées
        ProtectionJuridique retrieved1 = assertDoesNotThrow(() -> daoProtectionJuridique.findById(new RequeteSelectProtectionJuridiqueById(), "PJ1"));
        ProtectionJuridique retrieved2 = assertDoesNotThrow(() -> daoProtectionJuridique.findById(new RequeteSelectProtectionJuridiqueById(), "PJ2"));
        ProtectionJuridique retrieved3 = assertDoesNotThrow(() -> daoProtectionJuridique.findById(new RequeteSelectProtectionJuridiqueById(), "PJ3"));

        assertNotNull(retrieved1);
        assertNotNull(retrieved2);
        assertNotNull(retrieved3);

        // Vérification des données
        assertTrue(pj1.equals(retrieved1));
        assertTrue(pj2.equals(retrieved2));
        assertTrue(pj3.equals(retrieved3));
    }

    @Test
    @Order(2)
    public void testFindAllProtectionJuridique() {
        List<ProtectionJuridique> protectionJuridiques = assertDoesNotThrow(() -> daoProtectionJuridique.findAll());
        assertNotNull(protectionJuridiques);
        assertTrue(protectionJuridiques.size() >= 3);
    }

    @Test
    @Order(3)
    public void testUpdateProtectionJuridique() {
        ProtectionJuridique updatedProtectionJuridique = new ProtectionJuridique("PJ3", 60.0f, 30, "2021-01-01", "PJ2");

        // Mise à jour dans la BD
        assertDoesNotThrow(() -> daoProtectionJuridique.update(updatedProtectionJuridique));

        // Vérification de la mise à jour
        ProtectionJuridique retrieved = assertDoesNotThrow(() -> daoProtectionJuridique.findById(new RequeteSelectProtectionJuridiqueById(), "PJ3"));
        assertNotNull(retrieved);
        assertEquals(60.0f, retrieved.getValeurPJ());
        assertEquals(retrieved.getIDProtectionJuridique(), updatedProtectionJuridique.getIDProtectionJuridique());
        assertEquals(retrieved.getNbProtectionJuridique(), updatedProtectionJuridique.getNbProtectionJuridique());
        assertEquals(retrieved.getDatePJ(), updatedProtectionJuridique.getDatePJ());
        assertEquals(retrieved.getIDProtectionJuridiquePrecedente(), updatedProtectionJuridique.getIDProtectionJuridiquePrecedente());
    }

    @Test
    @Order(4)
    public void testDeleteProtectionJuridique() {
        // Création du ProtectionJuridique à supprimer
        ProtectionJuridique protectionJuridiqueToDelete = new ProtectionJuridique("PJ4", 30F, 10, "2020-01-01", null);

        // Insertion dans la BD
        try {
            daoProtectionJuridique.create(protectionJuridiqueToDelete);
        } catch (SQLException e) {
            e.printStackTrace();
        }

        assertDoesNotThrow(() -> daoProtectionJuridique.delete(protectionJuridiqueToDelete));

        // Vérification de la suppression
        try {
            assertNull(daoProtectionJuridique.findById(new RequeteSelectProtectionJuridiqueById(), "PJ4"));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @AfterAll
    public static void tearDown() {
        // Nettoyage des données du test
        try {
            // Suppression des ProtectionJuridiques
            ProtectionJuridique pj1 = daoProtectionJuridique.findById(new RequeteSelectProtectionJuridiqueById(), "PJ1");
            ProtectionJuridique pj2 = daoProtectionJuridique.findById(new RequeteSelectProtectionJuridiqueById(), "PJ2");
            ProtectionJuridique pj3 = daoProtectionJuridique.findById(new RequeteSelectProtectionJuridiqueById(), "PJ3");

            if (pj3 != null) {
                daoProtectionJuridique.delete(pj3);
            }
            if (pj2 != null) {
                daoProtectionJuridique.delete(pj2);
            }
            if (pj1 != null) {
                daoProtectionJuridique.delete(pj1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
