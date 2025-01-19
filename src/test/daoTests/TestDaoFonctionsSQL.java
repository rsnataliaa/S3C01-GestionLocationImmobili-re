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
    private static DaoDevis daoDevis;
    private static DaoFactureTravaux daoFactureTravaux;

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

    private static Devis devis1;
    private static Devis devis2;
    private static Devis devis3;

    private static FactureTravaux factureTravaux1;
    private static FactureTravaux factureTravaux2;
    private static FactureTravaux factureTravaux3;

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
        daoDevis = new DaoDevis();
        daoFactureTravaux = new DaoFactureTravaux();

        // Ajouts des objets nécessaires aux tests
        batiment1 = new Batiment("B1", "10 rue des Lilas", "31000", "Toulouse", "2004-01-01");
        batiment2 = new Batiment("B2", "20 avenue des Fleurs", "33000", "Bordeaux", "2004-02-01");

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
                assurance2.setAssuranceActifON(true);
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

                chargeBatiment1 = daoChargeBatiment.findById(new RequeteSelectChargeBatimentById(), "CH001");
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

        devis1 = new Devis("D1", "IUT", 1249.99f, "2023-01-15", "Installation d'un ascenseur dans le batiment B1 (10 rue des Lilas)");
        devis2 = new Devis("D2", "Orange Business", 449.49f, "2025-01-01", "Installation de la fibre optique dans le batiment B2 (20 avenue des Fleurs)");
        devis3 = new Devis("D3", "Tessts", 1.0f, "2024-12-01", "C'est pour les tests");

        try {
            daoDevis.create(devis1);
            daoDevis.create(devis2);
            daoDevis.create(devis3);
        } catch (SQLException e) {
            e.printStackTrace();
        }

        factureTravaux1 = new FactureTravaux("FT1", 1299.99f, "Installation d'un équipement", 1083.33f, 0.0f, "2025-01-01", devis1, bien1);
        factureTravaux2 = new FactureTravaux("FT2", 449.99f, "Amélioration connectivité", 374.99f, 0.1f, "2025-01-01", devis2, bien2);
        factureTravaux3 = new FactureTravaux("FT3", 115.0f, "Achat de fournitures", 109.52f, 0.0f, "2025-01-01", devis3, bien1);
        factureTravaux3.setTravauxActifON(true);

        try {
            daoFactureTravaux.create(factureTravaux1);
            daoFactureTravaux.create(factureTravaux2);
            daoFactureTravaux.create(factureTravaux3);

            factureTravaux1 = daoFactureTravaux.findById(new RequeteSelectFactureTravauxById(), "FT1");
            factureTravaux2 = daoFactureTravaux.findById(new RequeteSelectFactureTravauxById(), "FT2");
            factureTravaux3 = daoFactureTravaux.findById(new RequeteSelectFactureTravauxById(), "FT3");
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
                chargeLocation1 = daoChargeLocation.findById(new RequeteSelectChargeLocationById(), "CHL4");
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
        assertEquals(-18.01f, montantAPayerFloat);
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

        String[] params = {"P6", "CHL6"};
        BigDecimal resteAChargeBrut = (BigDecimal) assertDoesNotThrow(() -> daoFonctionsSQL.callSQLFunction(new RequeteAppelRegularisationChargesLocAnnuel(),
                chargeLocation1, params));

        assertNotNull(resteAChargeBrut);
        float resteACharge = resteAChargeBrut.floatValue();
        assertEquals(chargeLocation1.getResteACharge(), resteACharge);
        assertNotNull(assertDoesNotThrow(() -> daoProvision.findById(new RequeteSelectProvisionById(), "P6")));
    }

    @Test
    @Order(11)
    public void testAppelTotalLoyersPercus() {

        BigDecimal Total_Loyers_Percus = (BigDecimal) assertDoesNotThrow(() -> daoFonctionsSQL.callSQLFunction(new RequeteAppelTotal_Loyers_Percus(), null));
        assertNotNull(Total_Loyers_Percus);
        float TotalLoyers = Total_Loyers_Percus.floatValue();
        // Uniquement bail1 car bail2 est n'est plus actif
        assertEquals(bail1.getLoyerTTC(), TotalLoyers);
    }

    @Test
    @Order(12)
    public void testAppelRentabilite_Brute() {

        BigDecimal Rentabilite_Brute = (BigDecimal) assertDoesNotThrow(() -> daoFonctionsSQL.callSQLFunction(new RequeteAppelRentabilite_Brute(), null));
        assertNotNull(Rentabilite_Brute);
        float RentaBrute = Rentabilite_Brute.floatValue();
        // Calcul manuel (normal, car le totalChargesBatiment est = 0 vu qu'on vient d'insérer une nouvelle chargeBatiment)
        assertEquals(1, RentaBrute);
    }

    @Test
    @Order(13)
    public void testAppelTotalChargesBatiment() {

        BigDecimal TotalChargesBat = (BigDecimal) assertDoesNotThrow(() -> daoFonctionsSQL.callSQLFunction(new RequeteAppelTotal_Charges_Batiments(), null));
        assertNotNull(TotalChargesBat);
        float TotalChargesBatiment = TotalChargesBat.floatValue();
        // S'attend à 0, car aucune ChargeBatiment n'est active désormais après la RegularisationChargeLocAnnuel
        //      La BD attend qu'on en insère une nouvelle.
        assertEquals(0.0f, TotalChargesBatiment);
    }

    @Test
    @Order(14)
    public void testAppelCharges_Non_Recuperees() {
        ChargeLocation retrieved = assertDoesNotThrow(() -> daoChargeLocation.findById(new RequeteSelectChargeLocationById(), "CHL6"));

        BigDecimal CNotRecup = (BigDecimal) assertDoesNotThrow(() -> daoFonctionsSQL.callSQLFunction(new RequeteAppelCharges_Non_Recuperees(), null));
        assertNotNull(CNotRecup);
        float Charges_Non_Recuperees = CNotRecup.floatValue();
        assertEquals(retrieved.getResteACharge(), Charges_Non_Recuperees);
    }

    @Test
    @Order(15)
    public void testAppelTotal_A_Declarer() {

        BigDecimal Total_A_Declarer = (BigDecimal) assertDoesNotThrow(() -> daoFonctionsSQL.callSQLFunction(new RequeteAppelTotal_A_Declarer(), null));
        assertNotNull(Total_A_Declarer);
        float TotalA_Declarer = Total_A_Declarer.floatValue();
        // S'attend à 0, car aucune ChargeBatiment n'est active désormais après la RegularisationChargeLocAnnuel
        //      La BD attend qu'on en insère une nouvelle.
        assertEquals(0.0f, TotalA_Declarer);
    }

    @Test
    @Order(16)
    public void testAppelTotal_Travaux_Declares () {

        BigDecimal Total_Travaux_Declares = (BigDecimal) assertDoesNotThrow(() -> daoFonctionsSQL.callSQLFunction(new RequeteAppelTotal_Travaux_Declarés(), null));
        assertNotNull(Total_Travaux_Declares);
        float TotalTravauxDeclares = Total_Travaux_Declares.floatValue();
        // factureTravaux3 est la seule active
        assertEquals(factureTravaux3.getMontantADeclarer(), TotalTravauxDeclares);
    }

    @Test
    @Order(17)
    public void testAppelTaux_Occupation() {

        BigDecimal Taux_Occupation = (BigDecimal) assertDoesNotThrow(() -> daoFonctionsSQL.callSQLFunction(new RequeteAppelTaux_Occupation(), null));
        assertNotNull(Taux_Occupation);
        float TauxOccupation = Taux_Occupation.floatValue();
        // Diviser par 2, car 2 biens dans la BD lors du test
        assertEquals(50.0f, TauxOccupation);
    }

    @Test
    @Order(18)
    public void testAppelTotal_Primes_Assurance() {

        BigDecimal Total_Primes_Assurance = (BigDecimal) assertDoesNotThrow(() -> daoFonctionsSQL.callSQLFunction(new RequeteAppelTotal_Primes_Assurance(), null));
        assertNotNull(Total_Primes_Assurance);
        float TotalPrimesAssurance = Total_Primes_Assurance.floatValue();
        // Seulement assurance2 car assurance2 n'est pas active
        assertEquals(assurance2.getPrime(), TotalPrimesAssurance);
    }


    @AfterAll
    public static void teardown() {
        // Suppression des données créées lors des tests FonctionsSQL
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
            if (factureTravaux3 != null) {
                daoFactureTravaux.delete(factureTravaux3);
            }
            if (factureTravaux2 != null) {
                daoFactureTravaux.delete(factureTravaux2);
            }
            if (factureTravaux1 != null) {
                daoFactureTravaux.delete(factureTravaux1);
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
            if (devis3 != null) {
                daoDevis.delete(devis3);
            }
            if (devis2 != null) {
                daoDevis.delete(devis2);
            }
            if (devis1 != null) {
                daoDevis.delete(devis1);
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
