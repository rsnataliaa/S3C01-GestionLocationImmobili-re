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
        if (curseur.next()) {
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

            chargeBatiment.setMontantElectricite(curseur.getFloat("electricite"));
            chargeBatiment.setMontantADeclarer(curseur.getFloat("aDeclarer"));
            chargeBatiment.setMontantEntretien(curseur.getFloat("entretien"));
            chargeBatiment.setEauConsommation(curseur.getInt("eauConsommation"));
            chargeBatiment.setEauTotalFacture(curseur.getFloat("eauTotalFacture"));
            chargeBatiment.setEauMontantBaseCompteur(curseur.getFloat("eauCompteur"));
            chargeBatiment.setEauPrixMoyenConsommation(curseur.getFloat("eauPrixMoyenConso"));

            return chargeBatiment;
        } else {
            throw new SQLException("Aucune donnée trouvé pour cette charge de bâtiment");
        }
    }
}
