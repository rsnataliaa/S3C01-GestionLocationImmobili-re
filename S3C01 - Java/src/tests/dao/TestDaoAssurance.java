package tests.dao;

import modele.Assurance;
import modele.Batiment;
import modele.ProtectionJuridique;
import modele.dao.DaoAssurance;
import org.junit.jupiter.api.*;
import modele.dao.requetes.RequeteSelectAssuranceById;
import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestDaoAssurance {

    private static DaoAssurance daoAssurance;

    @BeforeAll
    public static void setUp() {
        // Initialisation de l'objet DAO
        daoAssurance = new DaoAssurance();
    }

    @Test
    @Order(1)
    public void testCreateMultipleAssurances() {
        Batiment batiment1 = new Batiment("B1", "10 rue des Lilas", "31000", "Toulouse", "2024-01-01");
        Batiment batiment2 = new Batiment("B2", "20 avenue des Fleurs", "33000", "Bordeaux", "2024-02-01");

        ProtectionJuridique pj1 = new ProtectionJuridique("PJ1", 30, 30, "2020-01-01",null);
        ProtectionJuridique pj2 = new ProtectionJuridique("PJ2", 30, 30, "2020-01-01","PJ1");

        Assurance assurance1 = new Assurance("A1", 1200.0f, pj1, 50.0f, "2024-01-01", batiment1, null);
        Assurance assurance2 = new Assurance("A2", 1500.0f, pj2, 60.0f, "2024-02-01", batiment2, null);
        Assurance assurance3 = new Assurance("A3", 1000.0f, pj1, 40.0f, "2024-03-01", batiment1, null);

        assertDoesNotThrow(() -> daoAssurance.create(assurance1));
        assertDoesNotThrow(() -> daoAssurance.create(assurance2));
        assertDoesNotThrow(() -> daoAssurance.create(assurance3));

        // Vérification que les assurances sont créées
        Assurance retrieved1 = assertDoesNotThrow(() -> daoAssurance.findById(new RequeteSelectAssuranceById(), "A1"));
        Assurance retrieved2 = assertDoesNotThrow(() -> daoAssurance.findById(new RequeteSelectAssuranceById(), "A2"));
        Assurance retrieved3 = assertDoesNotThrow(() -> daoAssurance.findById(new RequeteSelectAssuranceById(), "A3"));

        assertNotNull(retrieved1);
        assertNotNull(retrieved2);
        assertNotNull(retrieved3);

        assertEquals(1200.0f, retrieved1.getPrime());
        assertEquals(1500.0f, retrieved2.getPrime());
        assertEquals(1000.0f, retrieved3.getPrime());
    }

    @Test
    @Order(2)
    public void testFindAllAssurances() {
        List<Assurance> assurances = assertDoesNotThrow(() -> daoAssurance.findAll());
        assertNotNull(assurances);
        assertTrue(assurances.size() >= 3); // Vérifie qu'au moins 3 assurances existent
    }

    @Test
    @Order(3)
    public void testUpdateAssurance() {
        Batiment updatedBatiment = new Batiment("B1", "40 rue des Tulipes", "31000", "Toulouse", "2024-01-01");
        ProtectionJuridique updatedPJ = new ProtectionJuridique("PJ1", 30, 30, "2020-01-01",null);
        Assurance updatedAssurance = new Assurance("A1", 1400.0f, updatedPJ, 55.0f, "2024-01-01", updatedBatiment, null);

        assertDoesNotThrow(() -> daoAssurance.update(updatedAssurance));

        // Vérification de la mise à jour
        Assurance retrieved = assertDoesNotThrow(() -> daoAssurance.findById(new RequeteSelectAssuranceById(), "A1"));
        assertEquals(1400.0f, retrieved.getPrime());
        assertEquals(55.0f, retrieved.getQuotiteJurisprudence());
    }

    @Test
    @Order(4)
    public void testDeleteAssurance() {
        Assurance assuranceToDelete = new Assurance("A1", 1400.0f, null, 55.0f, "2024-01-01", null, null);

        assertDoesNotThrow(() -> daoAssurance.delete(assuranceToDelete));

        // Vérification que l'assurance est supprimée
        try {
            assertEquals(daoAssurance.findById(new RequeteSelectAssuranceById(), "A1"), null);
            daoAssurance.create(assuranceToDelete);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @AfterAll
    public static void tearDown() {
        // Nettoyage des données
        assertDoesNotThrow(() -> daoAssurance.delete(new Assurance("A1", 0, null, 0, "", null, null)));
        assertDoesNotThrow(() -> daoAssurance.delete(new Assurance("A2", 0, null, 0, "", null, null)));
        assertDoesNotThrow(() -> daoAssurance.delete(new Assurance("A3", 0, null, 0, "", null, null)));
    }
}
