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
            int FrequenceChargeElec = curseur.getInt("FrequenceChargeElec");
            int totalCotisationTaxeFonciere = curseur.getInt("TotalDesCotisations_TF");
            float OrdureMenagere = curseur.getFloat("OrdureMenagere");
            float Pourcentage = curseur.getFloat("Pourcentage");
            int frequenceChargeEau = curseur.getInt("FrequenceChargeEau");
            boolean CBActifON = false;
            if (curseur.getString("CBActifON") == "O") CBActifON = true;

            Batiment batiment = new DaoBatiment().findById(
                    new RequeteSelectBatimentById(), curseur.getString("IDBatiment"));

            ChargeBatiment chargeBatiment = new ChargeBatiment(IDChargeBatiment, AnneeCharge, FrequenceChargeElec,
                    totalCotisationTaxeFonciere, OrdureMenagere, Pourcentage, frequenceChargeEau, CBActifON, batiment);


            chargeBatiment.setMontantElectricite(curseur.getObject("electricite", Float.class));
            chargeBatiment.setMontantADeclarer(curseur.getObject("aDeclarer", Float.class));
            chargeBatiment.setMontantEntretien(curseur.getObject("entretien", Float.class));
            chargeBatiment.setEauConsommation(curseur.getObject("eauConsommation", Integer.class));
            chargeBatiment.setEauTotalFacture(curseur.getObject("eauTotalFacture", Float.class));
            chargeBatiment.setEauMontantBaseCompteur(curseur.getObject("eauCompteur", Float.class));
            chargeBatiment.setEauPrixMoyenConsommation(curseur.getObject("eauPrixMoyenConso", Float.class));

            return chargeBatiment;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
