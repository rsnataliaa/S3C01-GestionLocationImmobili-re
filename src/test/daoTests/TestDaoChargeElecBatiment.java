package daoTests;

import modele.Batiment;
import modele.ChargeElecBatiment;
import modele.ChargeBatiment;
import modele.dao.DaoBatiment;
import modele.dao.DaoChargeElecBatiment;
import modele.dao.DaoChargeBatiment;
import modele.dao.requetes.RequeteSelectBatimentById;
import modele.dao.requetes.RequeteSelectChargeBatimentById;
import org.junit.jupiter.api.*;

import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

import modele.dao.requetes.RequeteSelectChargeElecBatimentById;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)

public class TestDaoChargeElecBatiment {

    private static DaoChargeElecBatiment daoChargeElecBatiment;
    private static DaoChargeBatiment daoChargeBatiment;
    private static DaoBatiment daoBatiment;

    private static ChargeBatiment chargeBatiment1;
    private static ChargeBatiment chargeBatiment2;

    private static Batiment batiment1;
    private static Batiment batiment2;

    @BeforeAll
    public static void setUp() {
        // Initialisation de l'objet DAO
        daoChargeElecBatiment = new DaoChargeElecBatiment();
        daoChargeBatiment = new DaoChargeBatiment();
        daoBatiment = new DaoBatiment();

        // Création des objets nécessaires aux tests
        batiment1 = new Batiment("B1", "10 rue des Lilas", "31000", "Toulouse", "2000-01-01");
        batiment2 = new Batiment("B2", "20 avenue des Fleurs", "33000", "Bordeaux", "2000-02-01");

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

        chargeBatiment1 = new ChargeBatiment("CH001", "2025", 12, 5000, 190.75f,
                12.5f, 4, batiment1);
        chargeBatiment2 = new ChargeBatiment("CH002", "2024", 1, 2470, 57.45f,
                7.0f, 2, batiment2);

        try {
            if (daoChargeBatiment.findById(new RequeteSelectChargeBatimentById(), "CH001") == null) {
                daoChargeBatiment.create(chargeBatiment1);
            }
            if (daoChargeBatiment.findById(new RequeteSelectChargeBatimentById(), "CH002") == null) {
                daoChargeBatiment.create(chargeBatiment2);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Test
    @Order(1)
    public void testCreateMultipleChargeElecBatiments() {
        // Création des chargeElecBatiment
        ChargeElecBatiment chargeElecBatiment1 = new ChargeElecBatiment("CHEB1", "Janvier", 4500.0f, chargeBatiment1);
        ChargeElecBatiment chargeElecBatiment2 = new ChargeElecBatiment("CHEB2", "Mars", 2780.78f, chargeBatiment2);
        ChargeElecBatiment chargeElecBatiment3 = new ChargeElecBatiment("CHEB3", "Fevrier", 985.05f, chargeBatiment2);

        // Insertion dan la BD
        assertDoesNotThrow(() -> daoChargeElecBatiment.create(chargeElecBatiment1));
        assertDoesNotThrow(() -> daoChargeElecBatiment.create(chargeElecBatiment2));
        assertDoesNotThrow(() -> daoChargeElecBatiment.create(chargeElecBatiment3));

        // Vérification que les biens sont créés
        ChargeElecBatiment retrieved1 = assertDoesNotThrow(() -> daoChargeElecBatiment.findById(new RequeteSelectChargeElecBatimentById(), "CHEB1"));
        ChargeElecBatiment retrieved2 = assertDoesNotThrow(() -> daoChargeElecBatiment.findById(new RequeteSelectChargeElecBatimentById(), "CHEB2"));
        ChargeElecBatiment retrieved3 = assertDoesNotThrow(() -> daoChargeElecBatiment.findById(new RequeteSelectChargeElecBatimentById(), "CHEB3"));

        assertNotNull(retrieved1);
        assertNotNull(retrieved2);
        assertNotNull(retrieved3);

        // Vérification que les ID sont identiques
        assertEquals(retrieved1.getIDChargeElecBatiment(), chargeElecBatiment1.getIDChargeElecBatiment());
        assertEquals(retrieved2.getIDChargeElecBatiment(), chargeElecBatiment2.getIDChargeElecBatiment());
        assertEquals(retrieved3.getIDChargeElecBatiment(), chargeElecBatiment3.getIDChargeElecBatiment());

        // Vérification que les mois de charge sont identiques
        assertEquals(retrieved1.getMoisCharge(), chargeElecBatiment1.getMoisCharge());
        assertEquals(retrieved2.getMoisCharge(), chargeElecBatiment2.getMoisCharge());
        assertEquals(retrieved3.getMoisCharge(), chargeElecBatiment3.getMoisCharge());

        // Vérification que les valeurs charges sont identiques
        assertEquals(retrieved1.getValeurCharge(), chargeElecBatiment1.getValeurCharge());
        assertEquals(retrieved2.getValeurCharge(), chargeElecBatiment2.getValeurCharge());
        assertEquals(retrieved3.getValeurCharge(), chargeElecBatiment3.getValeurCharge());

        // Vérification que les charges bâtiments sont identiques
        assertEquals(retrieved1.getChargeBatiment().getIDChargeBatiment(), chargeElecBatiment1.getChargeBatiment().getIDChargeBatiment());
        assertEquals(retrieved2.getChargeBatiment().getIDChargeBatiment(), chargeElecBatiment2.getChargeBatiment().getIDChargeBatiment());
        assertEquals(retrieved3.getChargeBatiment().getIDChargeBatiment(), chargeElecBatiment3.getChargeBatiment().getIDChargeBatiment());
    }

    @Test
    @Order(2)
    public void testFindAllChargeBatiment() {
        List<ChargeElecBatiment> chargeElecBatiments = assertDoesNotThrow(() -> daoChargeElecBatiment.findAll());
        assertNotNull(chargeElecBatiments);
        assertTrue(chargeElecBatiments.size() >= 3); // Vérifie qu'au moins 3 biens existent
    }

    @Test
    @Order(3)
    public void testUpdateChargeElecBatiment() {
        ChargeElecBatiment updatedCHEB1 = new ChargeElecBatiment("CHEB1", "Decembre", 3000.0f, chargeBatiment1);

        // Mise à jour de la chargeElecBatiment ayant l'ID 'CHEB1'
        assertDoesNotThrow(() -> daoChargeElecBatiment.update(updatedCHEB1));

        // Vérification de la mise à jour
        ChargeElecBatiment retrieved = assertDoesNotThrow(() -> daoChargeElecBatiment.findById(new RequeteSelectChargeElecBatimentById(), "CHEB1"));
        assertEquals(retrieved.getIDChargeElecBatiment(), updatedCHEB1.getIDChargeElecBatiment());
        assertEquals(retrieved.getMoisCharge(), updatedCHEB1.getMoisCharge());
        assertEquals(retrieved.getValeurCharge(), updatedCHEB1.getValeurCharge());
        assertEquals(retrieved.getChargeBatiment().getIDChargeBatiment(), updatedCHEB1.getChargeBatiment().getIDChargeBatiment());
    }

    @Test
    @Order(4)
    public void testDeleteChargeElecBatiment() {
        // Création de la chargeElecBatiment à supprimer
        ChargeElecBatiment chargeElecBatimentToDelete = new ChargeElecBatiment("CHEB4", "Juin", 8714.0f, chargeBatiment2);

        // Insertion dans la BD
        try {
            daoChargeElecBatiment.create(chargeElecBatimentToDelete);
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Suppression du chargeElecBatiment
        assertDoesNotThrow(() -> daoChargeElecBatiment.delete(chargeElecBatimentToDelete));

        // Vérification que la chargeElecBatiment est supprimée
        try {
            assertNull(daoChargeElecBatiment.findById(new RequeteSelectChargeElecBatimentById(), "CHEB4"));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @AfterAll
    public static void tearDown() {
        // Nettoyage des données créées lors des tests
        try {
            ChargeElecBatiment chargeElecBatiment1 = daoChargeElecBatiment.findById(new RequeteSelectChargeElecBatimentById(), "CHEB1");
            ChargeElecBatiment chargeElecBatiment2 = daoChargeElecBatiment.findById(new RequeteSelectChargeElecBatimentById(), "CHEB2");
            ChargeElecBatiment chargeElecBatiment3 = daoChargeElecBatiment.findById(new RequeteSelectChargeElecBatimentById(), "CHEB3");
            ChargeElecBatiment chargeElecBatiment4 = daoChargeElecBatiment.findById(new RequeteSelectChargeElecBatimentById(), "CHEB4");

            if (chargeElecBatiment4 != null) {
                daoChargeElecBatiment.delete(chargeElecBatiment4);
            }
            if (chargeElecBatiment3 != null) {
                daoChargeElecBatiment.delete(chargeElecBatiment3);
            }
            if (chargeElecBatiment2 != null) {
                daoChargeElecBatiment.delete(chargeElecBatiment2);
            }
            if (chargeElecBatiment1 != null) {
                daoChargeElecBatiment.delete(chargeElecBatiment1);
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
