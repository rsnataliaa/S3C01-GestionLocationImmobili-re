package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.*;

public class DaoChargeLocation extends DaoModele<ChargeLocation> implements Dao<ChargeLocation> {

    @Override
    public List<ChargeLocation> findAll() throws SQLException {
        return find(new RequeteSelectChargeLocation());
    }

    @Override
    public void update(ChargeLocation obj) throws SQLException {
        ChargeLocation chargeLocation = new DaoChargeLocation().findById(new RequeteSelectChargeLocationById(), obj.getIDChargeLocation());
        if (chargeLocation != null) {
            try {
                miseAJour(new RequeteUpdateChargeLocation(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La ChargeLocation ne doit pas être vide et doit exister dans la BD");
        }
    }

    @Override
    public void create(ChargeLocation obj) throws SQLException {
        ChargeLocation chargeLocation = new DaoChargeLocation().findById(new RequeteSelectChargeLocationById(), obj.getIDChargeLocation());
        if (chargeLocation == null) {
            try {
                miseAJour(new RequeteCreateChargeLocation(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La ChargeLocation existe déjà dans la BD");
        }
    }

    @Override
    public void delete(ChargeLocation obj) throws SQLException {
        ChargeLocation chargeLocation = new DaoChargeLocation().findById(new RequeteSelectChargeLocationById(), obj.getIDChargeLocation());
        if (chargeLocation != null) {
            try {
                miseAJour(new RequeteDeleteChargeLocationById(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La ChargeLocation ne doit pas être vide et doit exister dans la BD");
        }
    }

    @Override
    protected ChargeLocation creerInstance(ResultSet curseur) throws SQLException {
        try {
            String iDChargeLocation = curseur.getString("IDChargeLocation");
            String dateCharge = String.valueOf(curseur.getDate("DateCharge"));
            int nbMois = curseur.getInt("NbMoisOccupation");
            int nouvelIndice = curseur.getInt("NouvelIndice");
            int ancienIndice = curseur.getInt("AncienIndice");
            Bail bail = new DaoBail().findById(new RequeteSelectBailById(), curseur.getString("IDContrat"));
            ChargeBatiment ChargeBatiment = new DaoChargeBatiment().findById(new RequeteSelectChargeBatimentById(), curseur.getString("IDChargeBatiment"));

            ChargeLocation chargeLoc = new ChargeLocation(iDChargeLocation, dateCharge, nbMois, nouvelIndice, ancienIndice, bail, ChargeBatiment);

            chargeLoc.setCLActifON(curseur.getString("CLActifON").equals("O"));
            chargeLoc.setConsommation(curseur.getObject("consommation", Float.class));
            chargeLoc.setPrixConso(curseur.getObject("prixConso", Float.class));
            chargeLoc.setLocationEau(curseur.getObject("locationEau", Float.class));
            chargeLoc.setTotalChargeEau(curseur.getObject("totalChargeEau", Float.class));
            chargeLoc.setMontantOrdureMenagere(curseur.getObject("ordureMenagere", Float.class));
            chargeLoc.setMontantElectricite(curseur.getObject("electricite", Float.class));
            chargeLoc.setMontantEntretien(curseur.getObject("entretien", Float.class));
            chargeLoc.setTotalCharges(curseur.getObject("totalCharge", Float.class));
            chargeLoc.setResteACharge(curseur.getObject("resteACharge", Float.class));
            chargeLoc.setNouvelleProvision(curseur.getObject("nouvelleProvision", Float.class));

            return chargeLoc;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
