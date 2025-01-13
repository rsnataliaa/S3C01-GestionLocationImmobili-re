package daoTests;

import modele.Batiment;
import modele.ChargeBatiment;
import modele.dao.DaoBatiment;
import modele.dao.DaoChargeBatiment;
import modele.dao.requetes.RequeteSelectBatimentById;
import modele.dao.requetes.RequeteSelectChargeBatimentById;
import org.junit.jupiter.api.*;

import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestDaoChargeBatiment {

    private static DaoChargeBatiment daoChargeBatiment;
    private static DaoBatiment daoBatiment;

    private static Batiment batiment1;
    private static Batiment batiment2;

    @BeforeAll
    public static void setUp() {
        // Initialisation de l'objet DAO
        daoChargeBatiment = new DaoChargeBatiment();
        daoBatiment = new DaoBatiment();

        // Ajouts des objets nécessaires à la création d'une Assurance
        batiment1 = new Batiment("B1", "10 rue des Lilas", "31000", "Toulouse", "2004-01-01");
        batiment2 = new Batiment("B2", "20 avenue des Fleurs", "33000", "Bordeaux", "2004-02-01");

        try {
            if (daoBatiment.findById(new RequeteSelectBatimentById(), "B1") == null) {
                daoBatiment.create(batiment1);
            }
            if (daoBatiment.findById(new RequeteSelectBatimentById(), "B2") == null) {
                daoBatiment.create(batiment2);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Test
    @Order(1)
    public void testCreateMultipleAssurances() {
        ChargeBatiment charge1 = new ChargeBatiment(
                "CH001",               // iDChargeBatiment
                "2025",                // anneeCharge
                12,           // frequenceChargeElec
                5000,                  // totalCotisationTaxeFonciere
                300.5f,                // montantOrdureMenagere
                12.5f,                 // pourcentage
                4,       // frequenceChargeEau
                "EnAttente",            // statutRegularisationBatiment
                batiment1                   // Batiment
        );

        ChargeBatiment charge2 = new ChargeBatiment(
                "CH002",               // iDChargeBatiment
                "2024",                // anneeCharge
                2,        // frequenceChargeElec
                4500,                  // totalCotisationTaxeFonciere
                250.75f,               // montantOrdureMenagere
                15.0f,                 // pourcentage
                12,           // frequenceChargeEau
                "Terminee",           // statutRegularisationBatiment
                batiment2                   // Batiment
        );

        ChargeBatiment charge3 = new ChargeBatiment(
                "CH003",               // iDChargeBatiment
                "2023",                // anneeCharge
                4,       // frequenceChargeElec
                6000,                  // totalCotisationTaxeFonciere
                400.0f,                // montantOrdureMenagere
                10.0f,                 // pourcentage
                1,              // frequenceChargeEau
                "EnAttente",       // statutRegularisationBatiment
                batiment1                   // Batiment
        );

        assertDoesNotThrow(() -> daoChargeBatiment.create(charge1));
        assertDoesNotThrow(() -> daoChargeBatiment.create(charge2));
        assertDoesNotThrow(() -> daoChargeBatiment.create(charge3));

        ChargeBatiment retrieved1 = assertDoesNotThrow(() -> daoChargeBatiment.findById(new RequeteSelectChargeBatimentById(), "CH001"));
        ChargeBatiment retrieved2 = assertDoesNotThrow(() -> daoChargeBatiment.findById(new RequeteSelectChargeBatimentById(), "CH002"));
        ChargeBatiment retrieved3 = assertDoesNotThrow(() -> daoChargeBatiment.findById(new RequeteSelectChargeBatimentById(), "CH003"));

        assertNotNull(retrieved1);
        assertNotNull(retrieved2);
        assertNotNull(retrieved3);

        assertEquals(charge1,retrieved1);
        assertEquals(charge2,retrieved2);
        assertEquals(charge3,retrieved3);

    }

    @Test
    @Order(2)
    public void testFindAllAssurances() {
        List<ChargeBatiment> charges = assertDoesNotThrow(() -> daoChargeBatiment.findAll());
        assertNotNull(charges);
        assertTrue(charges.size() >= 3); // Vérifie qu'au moins 3 assurances existent
    }

    @Test
    @Order(3)
    public void testUpdateAssurance() {
        ChargeBatiment charge1 = new ChargeBatiment(
                "CH001",               // iDChargeBatiment
                "2025",                // anneeCharge
                12,           // frequenceChargeElec
                5000,                  // totalCotisationTaxeFonciere
                190.75F,                // montantOrdureMenagere
                12.5f,                 // pourcentage
                4,       // frequenceChargeEau
                "EnAttente",            // statutRegularisationBatiment
                batiment1                   // Batiment
        );
        // Mise à jour dans la BD de l'assurance à l'id "A1"
        assertDoesNotThrow(() -> daoChargeBatiment.update(charge1));

        // Vérification de la mise à jour
        ChargeBatiment retrieved = assertDoesNotThrow(() -> daoChargeBatiment.findById(new RequeteSelectChargeBatimentById(), "CH001"));

        assertEquals(charge1, retrieved);
    }

    @Test
    @Order(4)
    public void testDeleteAssurance() {
            // Création de l'assurance à supprimer
        ChargeBatiment chargeToDelete = new ChargeBatiment(
                "CH004",               // iDChargeBatiment
                "2025",                // anneeCharge
                12,           // frequenceChargeElec
                5000,                  // totalCotisationTaxeFonciere
                300.5f,                // montantOrdureMenagere
                12.5f,                 // pourcentage
                4,       // frequenceChargeEau
                "Terminee",            // statutRegularisationBatiment
                batiment1                   // Batiment
        );
        // Ajout de l'assurance dans la BD
        try {
            if (daoChargeBatiment.findById(new RequeteSelectChargeBatimentById(), "CH004") == null) {
                daoChargeBatiment.create(chargeToDelete);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Suppression de l'assurance crée pour le test
        assertDoesNotThrow(() -> daoChargeBatiment.delete(chargeToDelete));

        // Vérification que l'assurance est supprimée
        try {
            assertNull(daoChargeBatiment.findById(new RequeteSelectChargeBatimentById(), "CH004"));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @AfterAll
    public static void tearDown() {
        // Suppression des assurances dans l'ordre inverse de leur dépendance
        try {
            ChargeBatiment charge1 = daoChargeBatiment.findById(new RequeteSelectChargeBatimentById(), "CH001");
            ChargeBatiment charge2 = daoChargeBatiment.findById(new RequeteSelectChargeBatimentById(), "CH002");
            ChargeBatiment charge3 = daoChargeBatiment.findById(new RequeteSelectChargeBatimentById(), "CH003");
            ChargeBatiment charge4 = daoChargeBatiment.findById(new RequeteSelectChargeBatimentById(), "CH004");

            if (charge1 != null) {
                daoChargeBatiment.delete(charge1);
            }
            if (charge2 != null) {
                daoChargeBatiment.delete(charge2);
            }
            if (charge3 != null) {
                daoChargeBatiment.delete(charge3);
            }
            if (charge4 != null) {
                daoChargeBatiment.delete(charge4);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Suppression des bâtiments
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
