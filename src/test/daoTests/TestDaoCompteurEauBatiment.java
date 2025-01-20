package daoTests;


import modele.CompteurEauBatiment;
import modele.ChargeBatiment;
import modele.Batiment;
import modele.dao.*;
import modele.dao.requetes.RequeteSelectBatimentById;
import modele.dao.requetes.RequeteSelectChargeBatimentById;
import modele.dao.requetes.RequeteSelectCompteurEauBatimentById;
import org.junit.jupiter.api.*;

import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestDaoCompteurEauBatiment {

    private static DaoCompteurEauBatiment daoCompteurEauBatiment;
    private static DaoChargeBatiment daoChargeBatiment;
    private static DaoBatiment daoBatiment;

    private static Batiment batiment1;
    private static Batiment batiment2;
    private static ChargeBatiment chargeBatiment1;
    private static ChargeBatiment chargeBatiment2;

    @BeforeAll
    public static void setUp() {
        // Initialisation des DAO's
        daoCompteurEauBatiment = new DaoCompteurEauBatiment();
        daoChargeBatiment = new DaoChargeBatiment();
        daoBatiment = new DaoBatiment();

        // Ajout des données nécessaires aux tests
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

        chargeBatiment1 = new ChargeBatiment("CH001", "2025", 1,
                5000, 300.5f, 12.5f, 4
                , batiment1);

        chargeBatiment2 = new ChargeBatiment("CH002", "2024", 6,
                4500, 250.75f, 15.0f, 12,
                 batiment2);

        try {
            if (daoChargeBatiment.findById(new RequeteSelectChargeBatimentById(), chargeBatiment1.getIDChargeBatiment()) == null)
                daoChargeBatiment.create(chargeBatiment1);
            if (daoChargeBatiment.findById(new RequeteSelectChargeBatimentById(), chargeBatiment2.getIDChargeBatiment()) == null)
                daoChargeBatiment.create(chargeBatiment2);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Test
    @Order(1)
    public void createMultipleCompteurEauBatiment() {

        CompteurEauBatiment compteurEauBatiment1 = new CompteurEauBatiment("CEB1", 1, 150.0f, 88.08f, "2022-04-12", null, chargeBatiment1);
        CompteurEauBatiment compteurEauBatiment2 = new CompteurEauBatiment("CEB2", 2, 217.45f, 97.42f, "2022-09-15", "CEB1", chargeBatiment1);
        CompteurEauBatiment compteurEauBatiment3 = new CompteurEauBatiment("CEB3", 4824, 497.09f, 142.01f, "2024-05-01", null, chargeBatiment2);

        // Insertion des compteursEauBatiment dans la BD
        assertDoesNotThrow(() -> daoCompteurEauBatiment.create(compteurEauBatiment1));
        assertDoesNotThrow(() -> daoCompteurEauBatiment.create(compteurEauBatiment2));
        assertDoesNotThrow(() -> daoCompteurEauBatiment.create(compteurEauBatiment3));

        // Vérification de l'insertion dans la BD
        CompteurEauBatiment retrieved1 = assertDoesNotThrow(() -> daoCompteurEauBatiment.findById(new RequeteSelectCompteurEauBatimentById(), "CEB1"));
        CompteurEauBatiment retrieved2 = assertDoesNotThrow(() -> daoCompteurEauBatiment.findById(new RequeteSelectCompteurEauBatimentById(), "CEB2"));
        CompteurEauBatiment retrieved3 = assertDoesNotThrow(() -> daoCompteurEauBatiment.findById(new RequeteSelectCompteurEauBatimentById(), "CEB3"));

        assertNotNull(retrieved1);
        assertNotNull(retrieved2);
        assertNotNull(retrieved3);

        // Vérification des données récoltées
        assertEquals(compteurEauBatiment1.getNumCompteur(), retrieved1.getNumCompteur());
        assertEquals(compteurEauBatiment2.getNumCompteur(), retrieved2.getNumCompteur());
        assertEquals(compteurEauBatiment3.getNumCompteur(), retrieved3.getNumCompteur());

        assertEquals(compteurEauBatiment1.getDateChargeEau(), retrieved1.getDateChargeEau());
        assertEquals(compteurEauBatiment2.getDateChargeEau(), retrieved2.getDateChargeEau());
        assertEquals(compteurEauBatiment3.getDateChargeEau(), retrieved3.getDateChargeEau());

        assertEquals(compteurEauBatiment1.getIndiceCompteur(), retrieved1.getIndiceCompteur());
        assertEquals(compteurEauBatiment2.getIndiceCompteur(), retrieved2.getIndiceCompteur());
        assertEquals(compteurEauBatiment3.getIndiceCompteur(), retrieved3.getIndiceCompteur());

        assertEquals(compteurEauBatiment1.getChargeBatiment().getIDChargeBatiment(), retrieved1.getChargeBatiment().getIDChargeBatiment());
        assertEquals(compteurEauBatiment2.getChargeBatiment().getIDChargeBatiment(), retrieved2.getChargeBatiment().getIDChargeBatiment());
        assertEquals(compteurEauBatiment3.getChargeBatiment().getIDChargeBatiment(), retrieved3.getChargeBatiment().getIDChargeBatiment());

        assertEquals(compteurEauBatiment1.getPartieFixe(), retrieved1.getPartieFixe());
        assertEquals(compteurEauBatiment2.getPartieFixe(), retrieved2.getPartieFixe());
        assertEquals(compteurEauBatiment3.getPartieFixe(), retrieved3.getPartieFixe());
    }

    @Test
    @Order(2)
    public void testFindAllCompteurEauBatiment() {
        List<CompteurEauBatiment> compteurEauBatiments = assertDoesNotThrow(() -> daoCompteurEauBatiment.findAll());
        assertNotNull(compteurEauBatiments);
        assertTrue(compteurEauBatiments.size() >= 3);
    }

    @Test
    @Order(3)
    public void testUpdateCompteurEauBatiment() {
        CompteurEauBatiment updatedCompteurEauBatiment = new CompteurEauBatiment("CEB1", 1, 142.81f, 98.58f, "2022-04-12", null, chargeBatiment1);

        // Mise à jour dans la BD du CompteurEauBatiment "CEB1"
        assertDoesNotThrow(() -> daoCompteurEauBatiment.update(updatedCompteurEauBatiment));

        // Vérification de la mise à jour
        CompteurEauBatiment retrieved = assertDoesNotThrow(() -> daoCompteurEauBatiment.findById(new RequeteSelectCompteurEauBatimentById(), "CEB1"));
        assertNotNull(retrieved);
        assertEquals(updatedCompteurEauBatiment.getNumCompteur(), retrieved.getNumCompteur());
        assertEquals(updatedCompteurEauBatiment.getDateChargeEau(), retrieved.getDateChargeEau());
        assertEquals(updatedCompteurEauBatiment.getPartieFixe(), retrieved.getPartieFixe());
        assertEquals(updatedCompteurEauBatiment.getChargeBatiment().getIDChargeBatiment(), retrieved.getChargeBatiment().getIDChargeBatiment());
    }

    @Test
    @Order(4)
    public void testDeleteCompteurEauBatiment() {
        // Création du CompteurEauBatiment à supprimer
        CompteurEauBatiment compteurEauBatimentToDelete = new CompteurEauBatiment("CEB4", 3, 100.0f, 97.42f, "2023-05-09", "CEB2", chargeBatiment1);

        // Ajout dans la BD
        try {
            daoCompteurEauBatiment.create(compteurEauBatimentToDelete);
            System.out.println("Insertion OK !");
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Suppression du compteurEauBatiment à supprimer (id: CEB4)
        assertDoesNotThrow(() -> daoCompteurEauBatiment.delete(compteurEauBatimentToDelete));

        // Vérification de la suppression
        try {
            assertNull(daoCompteurEauBatiment.findById(new RequeteSelectCompteurEauBatimentById(), "CEB4"));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @AfterAll
    public static void tearDown() {
        // Suppression des données créées lors des tests
        try {
            CompteurEauBatiment compteurEauBatiment1 = daoCompteurEauBatiment.findById(new RequeteSelectCompteurEauBatimentById(), "CEB1");
            CompteurEauBatiment compteurEauBatiment2 = daoCompteurEauBatiment.findById(new RequeteSelectCompteurEauBatimentById(), "CEB2");
            CompteurEauBatiment compteurEauBatiment3 = daoCompteurEauBatiment.findById(new RequeteSelectCompteurEauBatimentById(), "CEB3");
            CompteurEauBatiment compteurEauBatiment4 = daoCompteurEauBatiment.findById(new RequeteSelectCompteurEauBatimentById(), "CEB4");

            if (compteurEauBatiment4 != null) {
                daoCompteurEauBatiment.delete(compteurEauBatiment4);
            }
            if (compteurEauBatiment3 != null) {
                daoCompteurEauBatiment.delete(compteurEauBatiment3);
            }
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
