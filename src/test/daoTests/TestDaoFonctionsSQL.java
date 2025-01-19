package daoTests;

import modele.*;
import modele.dao.*;
import modele.dao.requetes.*;
import org.junit.jupiter.api.*;

import java.math.BigDecimal;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestDaoFonctionsSQL {

    private static DaoFonctionsSQL daoFonctionsSQL;
    private static DaoAssurance daoAssurance;
    private static DaoChargeLocation daoChargeLocation;
    private static DaoChargeBatiment daoChargeBatiment;
    private static DaoBatiment daoBatiment;
    private static DaoBail daoBail;
    private static DaoBien daoBien;
    private static DaoChargeElecBatiment daoChargeElecBatiment;
    private static DaoCompteurEauBatiment daoCompteurEauBatiment;
    private static DaoLocataire daoLocataire;
    private static DaoLocation daoLocation;
    private static DaoProtectionJuridique daoProtectionJuridique;
    private static DaoProvision daoProvision;

    private static Assurance assurance1;
    private static Assurance assurance2;

    private static ProtectionJuridique pj1;
    private static ProtectionJuridique pj2;

    private static Batiment batiment1;
    private static Batiment batiment2;

    private static ChargeBatiment chargeBatiment1;
    private static ChargeBatiment chargeBatiment2;

    private static Bien bien1;
    private static Bien bien2;

    private static Bail bail1;
    private static Bail bail2;

    private static ChargeElecBatiment chargeElecBatiment1;
    private static ChargeElecBatiment chargeElecBatiment2;

    private static CompteurEauBatiment compteurEauBatiment1;
    private static CompteurEauBatiment compteurEauBatiment2;
    private static CompteurEauBatiment compteurEauBatiment3;
    private static CompteurEauBatiment compteurEauBatiment4;

    private static ChargeLocation chargeLocation1;

    private static Locataire locataire1;
    private static Locataire locataire2;

    private static Location location1;
    private static Location location2;

    private static Provision provision1;
    private static Provision provision2;


    @BeforeAll
    public static void setUp() {
        // Initialisation des objets DAO
        daoFonctionsSQL = new DaoFonctionsSQL();
        daoAssurance = new DaoAssurance();
        daoProtectionJuridique = new DaoProtectionJuridique();
        daoChargeLocation = new DaoChargeLocation();
        daoChargeBatiment = new DaoChargeBatiment();
        daoBatiment = new DaoBatiment();
        daoBail = new DaoBail();
        daoBien = new DaoBien();
        daoChargeElecBatiment = new DaoChargeElecBatiment();
        daoCompteurEauBatiment = new DaoCompteurEauBatiment();
        daoLocataire = new DaoLocataire();
        daoLocation = new DaoLocation();
        daoProvision = new DaoProvision();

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

        pj1 = new ProtectionJuridique("PJ1", 30.0f, 5, "2020-01-01", null);
        pj2 = new ProtectionJuridique("PJ2", 30.0f, 5, "2021-01-01", "PJ1");

        try {
            if (daoProtectionJuridique.findById(new RequeteSelectProtectionJuridiqueById(), "PJ1") == null) {
                daoProtectionJuridique.create(pj1);
            }
            if (daoProtectionJuridique.findById(new RequeteSelectProtectionJuridiqueById(), "PJ2") == null) {
                daoProtectionJuridique.create(pj2);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        assurance1 = new Assurance("A1", 1200.0f, pj1, 0.5f, "2024-01-01", batiment1, null);
        assurance2 = new Assurance("A2", 1500.0f, pj2, 0.5f, "2024-02-01", batiment2, "A1");

        try {
            if (daoAssurance.findById(new RequeteSelectAssuranceById(), "A1") == null) {
                daoAssurance.create(assurance1);
            }
            if (daoAssurance.findById(new RequeteSelectAssuranceById(), "A2") == null) {
                daoAssurance.create(assurance2);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        chargeBatiment1 = new ChargeBatiment("CH001", "2025", 12, 500, 150.0f,
                10.0f, 4, batiment1);
        chargeBatiment2 = new ChargeBatiment("CH002", "2024", 1, 250, 50.0f,
                5.0f, 2, batiment2);

        try {
            if (daoChargeBatiment.findById(new RequeteSelectChargeBatimentById(), chargeBatiment1.getIDChargeBatiment()) == null) {
                chargeBatiment1.setCBActifON(true);
                daoChargeBatiment.create(chargeBatiment1);
                chargeBatiment1.setMontantEntretien(200.0f);
                daoChargeBatiment.update(chargeBatiment1);
            }
            if (daoChargeBatiment.findById(new RequeteSelectChargeBatimentById(), chargeBatiment2.getIDChargeBatiment()) == null) {
                chargeBatiment2.setCBActifON(true);
                daoChargeBatiment.create(chargeBatiment2);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        bien1 = new Bien("BI1", "1234", 120.0f, "Disponible", "3ème étage", batiment1, null);
        bien2 = new Bien("BI2", "5678", 75.0f, "Loué", "Rez-de-chaussée", batiment2, null);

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

        bail1 = new Bail("BA1", 445.0f, 445.0f, 1, "2023-01-01", 50.0f, bien1);
        bail2 = new Bail("BA2", 525.0f, 500.0f, 5, "2023-12-01", 75.0f, bien2);

        try {
            if (daoBail.findById(new RequeteSelectBailById(), bail1.getIDContrat()) == null) {
                bail1.setBailActifON(true);
                daoBail.create(bail1);
            }
            if (daoBail.findById(new RequeteSelectBailById(), bail2.getIDContrat()) == null) {
                daoBail.create(bail2);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        chargeElecBatiment1 = new ChargeElecBatiment("CHEB1", "Janvier", 4500.0f, chargeBatiment1);
        chargeElecBatiment2 = new ChargeElecBatiment("CHEB2", "Mars", 2780.78f, chargeBatiment2);

        try {
            if (daoChargeElecBatiment.findById(new RequeteSelectChargeElecBatimentById(), "CHEB1") == null) {
                daoChargeElecBatiment.create(chargeElecBatiment1);
            }
            if (daoChargeElecBatiment.findById(new RequeteSelectChargeElecBatimentById(), "CHEB2") == null) {
                daoChargeElecBatiment.create(chargeElecBatiment2);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        compteurEauBatiment1 = new CompteurEauBatiment("CEB1", 1, 100.0f, 20.0f, "2022-04-12", null, chargeBatiment1);
        compteurEauBatiment2 = new CompteurEauBatiment("CEB2", 2, 100.0f, 20.0f, "2022-04-12", null, chargeBatiment2);
        compteurEauBatiment3 = new CompteurEauBatiment("CEB3", 5, 100.0f, 20.0f, "2022-07-12", "CEB1", chargeBatiment1);
        compteurEauBatiment4 = new CompteurEauBatiment("CEB4", 7, 100.0f, 20.0f, "2023-10-12", "CEB2", chargeBatiment2);


        try {
            if (daoCompteurEauBatiment.findById(new RequeteSelectCompteurEauBatimentById(), "CEB1") == null) {
                daoCompteurEauBatiment.create(compteurEauBatiment1);
            }
            if (daoCompteurEauBatiment.findById(new RequeteSelectCompteurEauBatimentById(), "CEB2") == null) {
                daoCompteurEauBatiment.create(compteurEauBatiment2);
            }
            if (daoCompteurEauBatiment.findById(new RequeteSelectCompteurEauBatimentById(), "CEB3") == null) {
                daoCompteurEauBatiment.create(compteurEauBatiment3);
            }
            if (daoCompteurEauBatiment.findById(new RequeteSelectCompteurEauBatimentById(), "CEB4") == null) {
                daoCompteurEauBatiment.create(compteurEauBatiment4);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        locataire1 = new Locataire("L1", "AZERTY", "Azerty", "10 chemin de la salade Ponsan",
                "31400", "Toulouse", "2000-01-01", "+33600000000", "azerty@gmail.com",
                "Toulouse", "H");
        locataire2 = new Locataire("L2", "QSDFGH", "Qsdfgh", "1 avenue de Paris",
                "75140", "Paris", "1999-01-01", "+33700000000", "qsdfgh@gmail.com",
                "Paris", "F");

        try {
            if (daoLocataire.findById(new RequeteSelectLocataireById(), "L1") == null) {
                daoLocataire.create(locataire1);
            }
            if (daoLocataire.findById(new RequeteSelectLocataireById(), "L2") == null) {
                daoLocataire.create(locataire2);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        location1 = new Location(bail1, "2028-01-01", "2025-01-01", 0.0f, locataire1);
        location2 = new Location(bail2, "2028-01-01", "2024-01-01", 525.0f, locataire2);

        try {
            if (daoLocation.findById(new RequeteSelectLocationById(), "BA1") == null) {
                daoLocation.create(location1);
            }
            if (daoLocation.findById(new RequeteSelectLocationById(), "BA2") == null) {
                daoLocation.create(location2);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        provision1 = new Provision("P1", 600.0f, "2024-07-01", "2025-06-30", bail1);
        provision2 = new Provision("P2", 900.0f, "2024-07-01", "2025-06-30", bail2);

        try {
            if (daoProvision.findById(new RequeteSelectProvisionById(), "P1") == null) {
                provision1.setProvisionActifON(true);
                daoProvision.create(provision1);
            }
            if (daoProvision.findById(new RequeteSelectProvisionById(), "P2") == null) {
                provision2.setProvisionActifON(true);
                daoProvision.create(provision2);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        chargeLocation1 = new ChargeLocation("CHL4", "2024-07-01", 0, 5, 5, bail1, chargeBatiment1);

        try {
            if (daoChargeLocation.findById(new RequeteSelectChargeLocationById(), "CHL4") == null) {
                chargeLocation1.setCLActifON(true);
                daoChargeLocation.create(chargeLocation1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Test
    @Order(1)
    public void testAppelCreerChargeLocation() {

        ChargeLocation chargeLocationTest = new ChargeLocation("CHL5", "2025-01-01", 0, 5, 5, bail2, chargeBatiment2);

        assertDoesNotThrow(() -> daoFonctionsSQL.callSQLProcedure(new RequeteAppelCreerChargeLocation(), chargeLocationTest));

        ChargeLocation retrieved = assertDoesNotThrow(() -> daoChargeLocation.findById(new RequeteSelectChargeLocationById(), "CHL5"));
        assertNotNull(retrieved);
        assertEquals(retrieved.getIDChargeLocation(), chargeLocationTest.getIDChargeLocation());
        assertEquals(retrieved.getBail().getIDContrat(), chargeLocationTest.getBail().getIDContrat());
        assertEquals(retrieved.getDateCharge(), chargeLocationTest.getDateCharge());
        assertNotEquals(retrieved.getCLActifON(), chargeLocationTest.getCLActifON());
    }

    @Test
    @Order(2)
    public void testAppelGet_Default_QuotiteProvisions() {

        Provision provisionTest = new Provision("P5", 600.0f, "2027-12-21", "2028-12-20", bail2);

        try {
            daoProvision.create(provisionTest);
        } catch (SQLException e) {
            e.printStackTrace();
        }

        Float defProvision = (Float) assertDoesNotThrow(() -> daoFonctionsSQL.callSQLFunction(new RequeteAppelGet_Default_QuotiteProvisions(), provisionTest));

        try {
            daoProvision.delete(provisionTest);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Test
    @Order(3)
    public void testAppelGet_Previous_Assurance() {

        Assurance assuranceTest = new Assurance("A3", 1600.0f, pj2, 0.6f, "2024-02-01", batiment1, "A1");

        try {
            if (daoAssurance.findById(new RequeteSelectAssuranceById(), "A3") == null) {
                daoAssurance.create(assuranceTest);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        String idAssurancePrecAss = (String) assertDoesNotThrow(() -> daoFonctionsSQL.callSQLFunction(new RequeteAppelGet_Previous_Assurance(), assuranceTest));
        assertNotNull(idAssurancePrecAss);
        assertEquals(idAssurancePrecAss, assuranceTest.getNumContrat());

        String idAssurancePrecBat = (String) assertDoesNotThrow(() -> daoFonctionsSQL.callSQLFunction(new RequeteAppelGet_Previous_Assurance(), batiment1));
        assertNotNull(idAssurancePrecBat);
        assertEquals(idAssurancePrecBat, assuranceTest.getNumContrat());
    }

    @Test
    @Order(4)
    public void testAppelGet_Previous_Indice() {
        BigDecimal indicePrec = (BigDecimal) assertDoesNotThrow(() -> daoFonctionsSQL.callSQLFunction(new RequeteAppelGet_Previous_Indice(), location1));
        Integer indicePrecInt = indicePrec.intValue();
        assertNotNull(indicePrecInt);
        assertEquals(location2.getIndiceInitial(), indicePrecInt);
    }

    @Test
    @Order(5)
    public void testAppelGet_Previous_NumCompteur() {
        String numCompteurPrec = (String) assertDoesNotThrow(() -> daoFonctionsSQL.callSQLFunction(new RequeteAppelGet_Previous_NumCompteur(), batiment1));
        assertNotNull(numCompteurPrec);
        assertEquals(compteurEauBatiment3.getNumCompteur(), numCompteurPrec);
    }

    @Test
    @Order(6)
    public void testAppelGet_Previous_PJ() {
        String lastPJ = (String) assertDoesNotThrow(() -> daoFonctionsSQL.callSQLFunction(new RequeteAppelGet_Previous_PJ(), null));
        assertNotNull(lastPJ);
        assertEquals(pj2.getIDProtectionJuridique(), lastPJ);
    }

    @Test
    @Order(7)
    public void testAppelMettreFinABail() {

        ChargeLocation chargeLocationTest = assertDoesNotThrow(() -> daoChargeLocation.findById(new RequeteSelectChargeLocationById(), "CHL5"));
        ChargeBatiment updateChargeBatiment = assertDoesNotThrow(() -> daoChargeBatiment.findById(new RequeteSelectChargeBatimentById(),
                chargeLocationTest.getChargeBatiment().getIDChargeBatiment()));
        updateChargeBatiment.setMontantEntretien(120.0f);
        assertDoesNotThrow(() -> daoChargeBatiment.update(updateChargeBatiment));
        assertDoesNotThrow(() -> daoChargeLocation.update(chargeLocationTest));

        BigDecimal montantAPayer = (BigDecimal) assertDoesNotThrow(() -> daoFonctionsSQL.callSQLFunction(new RequeteAppelMettreFinABail(), bail2));
        Float montantAPayerFloat = montantAPayer.floatValue();
        assertNotNull(montantAPayerFloat);
        assertEquals(2705.78f, montantAPayerFloat);
    }

    @Test
    @Order(8)
    public void testAppelDesactiverChargeLocation() {

        ChargeLocation chargeLocationTest = assertDoesNotThrow(() -> daoChargeLocation.findById(new RequeteSelectChargeLocationById(), "CHL5"));

        assertDoesNotThrow(() -> daoFonctionsSQL.callSQLProcedure(new RequeteAppelDesactiverChargesLocation(), chargeLocationTest));

        ChargeLocation retrieved = assertDoesNotThrow(() -> daoChargeLocation.findById(new RequeteSelectChargeLocationById(), "CHL5"));
        assertNotNull(retrieved);
        assertEquals(retrieved.getIDChargeLocation(), chargeLocationTest.getIDChargeLocation());
        assertEquals(retrieved.getDateCharge(), chargeLocationTest.getDateCharge());
        assertEquals(retrieved.getBail().getIDContrat(), chargeLocationTest.getBail().getIDContrat());
        assertFalse(retrieved.getCLActifON());
    }

    @Test
    @Order(9)
    public void testAppelRevenusMensuels() {

        BigDecimal revenus = (BigDecimal) assertDoesNotThrow(() -> daoFonctionsSQL.callSQLFunction(new RequeteAppelRevenusMensuels(), null));
        assertNotNull(revenus);
        int revenusMensuels = revenus.intValue();

        // Le bail2 étant désactivé par une fonction précédente du test, il reste le bail1 uniquement
        assertEquals(bail1.getLoyerTTC(), revenusMensuels);
    }

    @Test
    @Order(10)
    public void testAppelRegulationChargesLocAnnuel() {
        try {
            chargeLocation1 = daoChargeLocation.findById(new RequeteSelectChargeLocationById(), "CHL4");
        } catch (SQLException e) {
            e.printStackTrace();
        }

        String[] params = {"P6", "CHL6"};
        BigDecimal resteAChargeBrut = (BigDecimal) assertDoesNotThrow(() -> daoFonctionsSQL.callSQLFunction(new RequeteAppelRegularisationChargesLocAnnuel(),
                chargeLocation1, params));
        assertNotNull(resteAChargeBrut);
        float resteACharge = resteAChargeBrut.floatValue();
        assertEquals(chargeLocation1.getResteACharge(), resteACharge);
        assertNotNull(assertDoesNotThrow(() -> daoProvision.findById(new RequeteSelectProvisionById(), "P6")));
    }


    @AfterAll
    public static void teardown() {
        // Suppression des données créées lors des tests
        try {
            ChargeLocation chargeLocationTest1 = daoChargeLocation.findById(new RequeteSelectChargeLocationById(), "CHL5");
            ChargeLocation chargeLocationTest2 = daoChargeLocation.findById(new RequeteSelectChargeLocationById(), "CHL6");
            Provision provisionTest2 = daoProvision.findById(new RequeteSelectProvisionById(), "P6");
            Provision provisionTest1 = daoProvision.findById(new RequeteSelectProvisionById(), "P5");
            Assurance assuranceTest = daoAssurance.findById(new RequeteSelectAssuranceById(), "A3");

            if (provisionTest2 != null) {
                daoProvision.delete(provisionTest2);
            }
            if (provisionTest1 != null) {
                daoProvision.delete(provisionTest1);
            }
            if (chargeLocationTest2 != null) {
                daoChargeLocation.delete(chargeLocationTest2);
            }
            if (chargeLocationTest1 != null) {
                daoChargeLocation.delete(chargeLocationTest1);
            }
            if (assuranceTest != null) {
                daoAssurance.delete(assuranceTest);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        try {
            if (chargeLocation1 != null) {
                daoChargeLocation.delete(chargeLocation1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        try {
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
            if (provision2 != null) {
                daoProvision.delete(provision2);
            }
            if (provision1 != null) {
                daoProvision.delete(provision1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        try {
            if (location2 != null) {
                daoLocation.delete(location2);
            }
            if (location1 != null) {
                daoLocation.delete(location1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        try {
            if (locataire2 != null) {
                daoLocataire.delete(locataire2);
            }
            if (locataire1 != null) {
                daoLocataire.delete(locataire1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        try {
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
            if (assurance2 != null) {
                daoAssurance.delete(assurance2);
            }
            if (assurance1 != null) {
                daoAssurance.delete(assurance1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        try {
            if (pj2 != null) {
                daoProtectionJuridique.delete(pj2);
            }
            if (pj1 != null) {
                daoProtectionJuridique.delete(pj1);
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
