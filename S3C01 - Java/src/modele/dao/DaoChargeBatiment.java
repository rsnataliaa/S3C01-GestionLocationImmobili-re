package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.*;

public class DaoChargeBatiment extends DaoModele<ChargeBatiment> implements Dao<ChargeBatiment> {

    @Override
    public List<ChargeBatiment> findAll() throws SQLException {
        return find(new RequeteSelectChargeBatiment());
    }

    @Override
    public void update(ChargeBatiment obj) throws SQLException {
        ChargeBatiment chargeBatiment = new DaoChargeBatiment().findById(new RequeteSelectChargeBatimentById(), obj.getIDChargeBatiment());
        if (chargeBatiment != null) {
            try {
                miseAJour(new RequeteUpdateChargeBatiment(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La ChargeBatiment ne doit pas être vide et doit exister dans la BD");
        }
    }

    @Override
    public void create(ChargeBatiment obj) throws SQLException {
        ChargeBatiment chargeBatiment = new DaoChargeBatiment().findById(new RequeteSelectChargeBatimentById(), obj.getIDChargeBatiment());
        if (chargeBatiment == null) {
            try {
                miseAJour(new RequeteCreateChargeBatiment(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La ChargeBatiment existe déjà dans la BD");
        }
    }

    @Override
    public void delete(ChargeBatiment obj) throws SQLException {
        ChargeBatiment chargeBatiment = new DaoChargeBatiment().findById(new RequeteSelectChargeBatimentById(), obj.getIDChargeBatiment());
        if (chargeBatiment != null) {
            try {
                miseAJour(new RequeteDeleteChargeBatimentById(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La ChargeBatiment ne doit pas être vide et doit exister dans la BD");
        }
    }

    @Override
    protected ChargeBatiment creerInstance(ResultSet curseur) throws SQLException {
        try {
            String IDChargeBatiment = curseur.getString("IDChargeBatiment");
            String AnneeCharge = curseur.getString("AnneeCharge");
            String FrequenceChargeElec = curseur.getString("FrequenceChargeElec");
            int totalCotisationTaxeFonciere = curseur.getInt("TotalDesCotisations_TF");
            float OrdureMenagere = curseur.getFloat("OrdureMenagere");
            float Pourcentage = curseur.getFloat("Pourcentage");
            String frequenceChargeEau = curseur.getString("FrequenceChargeEau");
            String StatutRegularisationBatiment = curseur.getString("StatutRegularisationBatiment");

            Batiment batiment = new DaoBatiment().findById(
                    new RequeteSelectBatimentById(), curseur.getString("IDBatiment"));

            ChargeBatiment chargeBatiment = new ChargeBatiment(IDChargeBatiment, AnneeCharge, FrequenceChargeElec,
                    totalCotisationTaxeFonciere, OrdureMenagere, Pourcentage, frequenceChargeEau, StatutRegularisationBatiment, batiment);

            if (curseur.getFloat("electricite") > 0.0) {
                chargeBatiment.setMontantElectricite(curseur.getFloat("electricite"));
            }

            if (curseur.getFloat("aDeclarer") > 0.0) {
                chargeBatiment.setMontantADeclarer(curseur.getFloat("aDeclarer"));
            }

            if (curseur.getFloat("entretien") > 0.0) {
                chargeBatiment.setMontantEntretien(curseur.getFloat("entretien"));
            }

            if (curseur.getInt("eauConsommation") > 0.0) {
                chargeBatiment.setEauConsommation(curseur.getInt("eauConsommation"));
            }

            if (curseur.getFloat("eauTotalFacture") > 0.0) {
                chargeBatiment.setEauTotalFacture(curseur.getFloat("eauTotalFacture"));
            }

            if (curseur.getFloat("eauCompteur") > 0.0) {
                chargeBatiment.setEauMontantBaseCompteur(curseur.getFloat("eauCompteur"));
            }

            if (curseur.getFloat("eauPrixMoyenConso") > 0.0) {
                chargeBatiment.setEauPrixMoyenConsommation(curseur.getFloat("eauPrixMoyenConso"));
            }
            return chargeBatiment;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
