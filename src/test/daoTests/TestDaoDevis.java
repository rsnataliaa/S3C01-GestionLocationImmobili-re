package daoTests;


import modele.Devis;
import modele.dao.DaoDevis;
import org.junit.jupiter.api.*;
import modele.dao.requetes.RequeteSelectDevisById;

import java.util.List;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestDaoDevis {

    private static DaoDevis daoDevis;

    @BeforeAll
    public static void setUp() {
        // Initialisation des objets DAO
        daoDevis = new DaoDevis();
    }

    @Test
    @Order(1)
    public void testCreateMultipleDevis() {

        Devis devis1 = new Devis("D1", "IUT", 1249.99f, "2023-01-15", "Installation d'un ascenseur dans le batiment B1 (10 rue des Lilas)");
        Devis devis2 = new Devis("D2", "Orange Buisness", 449.49f, "2025-01-01", "Installation de la fibre optique dans le batiment B2 (20 avenue des Fleurs)");
        Devis devis3 = new Devis("D3", "Vittel", 99.0f, "2020-05-18", "Devis pour une caisse de bouteille d'eau");

        // Test de l'insertion dans la BD
        assertDoesNotThrow(() -> daoDevis.create(devis1));
        assertDoesNotThrow(() -> daoDevis.create(devis2));
        assertDoesNotThrow(() -> daoDevis.create(devis3));

        // Vérification que les devis sont créées
        Devis retrieved1 = assertDoesNotThrow(() -> daoDevis.findById(new RequeteSelectDevisById(), devis1.getNumDevis()));
        Devis retrieved2 = assertDoesNotThrow(() -> daoDevis.findById(new RequeteSelectDevisById(), devis2.getNumDevis()));
        Devis retrieved3 = assertDoesNotThrow(() -> daoDevis.findById(new RequeteSelectDevisById(), devis3.getNumDevis()));

        assertNotNull(retrieved1);
        assertNotNull(retrieved2);
        assertNotNull(retrieved3);

        // Test des ID's identiques
        assertEquals(devis1.getNumDevis(), retrieved1.getNumDevis());
        assertEquals(devis2.getNumDevis(), retrieved2.getNumDevis());
        assertEquals(devis3.getNumDevis(), retrieved3.getNumDevis());

        // Test des entreprises identiques
        assertEquals(devis1.getEntreprise(), retrieved1.getEntreprise());
        assertEquals(devis2.getEntreprise(), retrieved2.getEntreprise());
        assertEquals(devis3.getEntreprise(), retrieved3.getEntreprise());

        // Test des montants identiques
        assertEquals(devis1.getMontant(), retrieved1.getMontant());
        assertEquals(devis2.getMontant(), retrieved2.getMontant());
        assertEquals(devis3.getMontant(), retrieved3.getMontant());

        // Test des descriptions identiques
        assertEquals(devis1.getDescription(), retrieved1.getDescription());
        assertEquals(devis2.getDescription(), retrieved2.getDescription());
        assertEquals(devis3.getDescription(), retrieved3.getDescription());

        // Test des dates de devis identiques
        assertEquals(devis1.getDateDevis(), retrieved1.getDateDevis());
        assertEquals(devis2.getDateDevis(), retrieved2.getDateDevis());
        assertEquals(devis3.getDateDevis(), retrieved3.getDateDevis());
    }

    @Test
    @Order(2)
    public void testFindAllDevis() {
        List<Devis> devisList = assertDoesNotThrow(() -> daoDevis.findAll());
        assertNotNull(devisList);
        assertTrue(devisList.size() >= 3);
    }

    @Test
    @Order(3)
    public void testUpdateDevis() {
        Devis updatedDevis = new Devis("D1", "Stana", 1249.99f, "2023-01-15", "Installation d'un ascenseur dans le batiment B1 (10 rue des Lilas)");

        // Mise à jour dans la BD du devis
        assertDoesNotThrow(() -> daoDevis.update(updatedDevis));

        // Vérification de la mise à jour
        Devis retrieved = assertDoesNotThrow(() -> daoDevis.findById(new RequeteSelectDevisById(), updatedDevis.getNumDevis()));
        assertNotNull(retrieved);
        assertEquals(updatedDevis.getNumDevis(), retrieved.getNumDevis());
        assertEquals(updatedDevis.getEntreprise(), retrieved.getEntreprise());
        assertEquals(updatedDevis.getDateDevis(), retrieved.getDateDevis());
        assertEquals(updatedDevis.getDescription(), retrieved.getDescription());
        assertEquals(updatedDevis.getMontant(), retrieved.getMontant());
        assertEquals(updatedDevis.getDateDevis(), retrieved.getDateDevis());
    }

    @Test
    @Order(4)
    public void testDeleteDevis() {
        Devis devisToDelete = new Devis("D4", "Airbus", 1000000.0f, "2025-01-01", "Achat d'un avion parce que tkt");

        // Ajout dans la BD
        try {
            if (daoDevis.findById(new RequeteSelectDevisById(), "D4") == null) {
                daoDevis.create(devisToDelete);
            }
            System.out.println("Insertion OK !");
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Suppression du devis à supprimer
        assertDoesNotThrow(() -> daoDevis.delete(devisToDelete));

        // Vérification de la suppression
        try {
            assertNull(daoDevis.findById(new RequeteSelectDevisById(), "D4"));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @AfterAll
    public static void tearDown() {
        // Suppression des données créées lors des tests
        try {
            Devis devis1 = daoDevis.findById(new RequeteSelectDevisById(), "D1");
            Devis devis2 = daoDevis.findById(new RequeteSelectDevisById(), "D2");
            Devis devis3 = daoDevis.findById(new RequeteSelectDevisById(), "D3");
            Devis devis4 = daoDevis.findById(new RequeteSelectDevisById(), "D4");

            if (devis1 != null) {
                daoDevis.delete(devis1);
            }
            if (devis2 != null) {
                daoDevis.delete(devis2);
            }
            if (devis3 != null) {
                daoDevis.delete(devis3);
            }
            if (devis4 != null) {
                daoDevis.delete(devis4);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
