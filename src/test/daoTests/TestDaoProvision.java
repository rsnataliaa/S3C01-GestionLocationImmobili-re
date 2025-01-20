package daoTests;

import modele.*;
import modele.dao.*;
import modele.dao.requetes.*;
import org.junit.jupiter.api.*;

import java.util.List;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestDaoProvision {

    private static Bien bien1;
    private static Bien bien2;
    private static Batiment batiment1;
    private static Batiment batiment2;
    private static Bail bail1;
    private static Bail bail2;
    private static Bail bail3;
    private static DaoBatiment daoBatiment;
    private static DaoBien daoBien;
    private static DaoProvision daoProvision;
    private static DaoBail daoBail;
    private static DaoLocataire daoLocataire;

    @BeforeAll
    public static void setUp() {
        // Initialisation des DAO's
        daoProvision = new DaoProvision();
        daoBatiment = new DaoBatiment();
        daoBien = new DaoBien();
        daoBail = new DaoBail();
        daoLocataire = new DaoLocataire();

        // Création des objets nécessaires aux tests
        batiment1 = new Batiment("B1", "10 rue des Lilas", "31000", "Toulouse", "2024-01-01");
        batiment2 = new Batiment("B2", "20 avenue des Fleurs", "33000", "Bordeaux", "2024-02-01");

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

        bien1 = new Bien("BI1", "007", 15.0f, "Disponible", "rez-de-chaussé", batiment1, null);
        bien2 = new Bien("BI2", "7410", 11.85f, "EnRenovation", "Étage -1", batiment1, "BI1");

        try {
            if (daoBien.findById(new RequeteSelectBienById(), bien1.getIDBien()) == null) {
                daoBien.create(bien1);
            }
            if (daoBien.findById(new RequeteSelectBienById(), bien2.getIDBien()) == null) {
                daoBien.create(bien2);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        bail1 = new Bail("BA1", 445.0f, 445.0f, 1, "2025-01-01", 50.0f, bien1);
        bail2 = new Bail("BA2", 525.0f, 500.0f, 5, "2024-12-01", 75.0f, bien2);
        bail3 = new Bail("BA3", 300.0f, 300.0f, 102, "2024-09-01", 500.f, bien2);

        try {
            if (daoBail.findById(new RequeteSelectBailById(), bail1.getIDContrat()) == null) {
                daoBail.create(bail1);
            }
            if (daoBail.findById(new RequeteSelectBailById(), bail2.getIDContrat()) == null) {
                daoBail.create(bail2);
            }
            if (daoBail.findById(new RequeteSelectBailById(), bail3.getIDContrat()) == null) {
                daoBail.create(bail3);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Test
    @Order(1)
    public void createMultipleProvisions() {
        // Création des Provisions
        Provision provision1 = new Provision("P1", 100F, "2025-01-01", "2026-01-01", bail1);
        Provision provision2 = new Provision("P2", 100F, "2025-01-01", "2026-01-01", bail2);
        Provision provision3 = new Provision("P3", 100F, "2025-01-01", "2026-01-01", bail3);

        // Insertion dans la BD
        assertDoesNotThrow(() -> daoProvision.create(provision1));
        assertDoesNotThrow(() -> daoProvision.create(provision2));
        assertDoesNotThrow(() -> daoProvision.create(provision3));

        // Vérification que les Provisions ont bien été insérés
        Provision retrieved1 = assertDoesNotThrow(() -> daoProvision.findById(new RequeteSelectProvisionById(), "P1"));
        Provision retrieved2 = assertDoesNotThrow(() -> daoProvision.findById(new RequeteSelectProvisionById(), "P2"));
        Provision retrieved3 = assertDoesNotThrow(() -> daoProvision.findById(new RequeteSelectProvisionById(), "P3"));

        assertNotNull(retrieved1);
        assertNotNull(retrieved2);
        assertNotNull(retrieved3);

        assertTrue(provision1.equals(retrieved1));
        assertTrue(provision2.equals(retrieved2));
        assertTrue(provision3.equals(retrieved3));
    }

    @Test
    @Order(2)
    public void testFindAllProvisions() {
        List<Provision> Provisions = assertDoesNotThrow(() -> daoProvision.findAll());
        assertNotNull(Provisions);
        assertTrue(Provisions.size() >= 2);
    }

    @Test
    @Order(3)
    public void testUpdateProvision() {
        Provision updatedProvision = new Provision("P1", 200F, "2025-01-01", "2026-01-01", bail1);

        assertDoesNotThrow(() -> daoProvision.update(updatedProvision));

        Provision retrieved = assertDoesNotThrow(() -> daoProvision.findById(new RequeteSelectProvisionById(), "P1"));
        assertNotNull(retrieved);
        assertTrue(updatedProvision.equals(retrieved));
    }

    @Test
    @Order(4)
    public void testDeleteProvision() {
        Provision provisionASup = assertDoesNotThrow(() -> daoProvision.findById(new RequeteSelectProvisionById(), "P3"));

        // Suppression du bien
        assertDoesNotThrow(() -> daoProvision.delete(provisionASup));

        // Vérification de la suppression
        try {
            assertNull(daoProvision.findById(new RequeteSelectProvisionById(), "P3"));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @AfterAll
    public static void tearDown() {
        // Nettoyage des données du test
        try {
            // Suppression des Provisions créés
            Provision provision1 = daoProvision.findById(new RequeteSelectProvisionById(), "P1");
            Provision provision2 = daoProvision.findById(new RequeteSelectProvisionById(), "P2");
            Provision provision3 = daoProvision.findById(new RequeteSelectProvisionById(), "P3");

            if (provision1 != null) {
                daoProvision.delete(provision1);
            }
            if (provision2 != null) {
                daoProvision.delete(provision2);
            }
            if (provision3 != null) {
                daoProvision.delete(provision3);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        try {
            if (bail3 != null) {
                daoBail.delete(bail3);
            }
            if (bail2 != null) {
                daoBail.delete(bail2);
            }
            if (bail1 != null) {
                daoBail.delete(bail1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        try {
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
