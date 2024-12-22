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
        if (curseur.next()) {
            String iDChargeLocation = curseur.getString("IDChargeLocation");
            String dateCharge = String.valueOf(curseur.getDate("DateCharge"));
            int nbMois = curseur.getInt("NbMoisOccupation");
            int nouvelIndice = curseur.getInt("NouvelIndice");
            int ancienIndice = curseur.getInt("AncienIndice");
            String statutRegularisation = curseur.getString("StatutRegularisationLocation");
            Bail bail = new DaoBail().findById(new RequeteSelectBail(), curseur.getString("IDContrat"));
            ChargeBatiment ChargeBatiment = new DaoChargeBatiment().findById(new RequeteSelectChargeBatiment(), curseur.getString("IDChargeBatiment"));

            ChargeLocation chargeLoc = new ChargeLocation(iDChargeLocation, dateCharge, nbMois, nouvelIndice, ancienIndice, statutRegularisation, bail, ChargeBatiment);

            chargeLoc.setConsommation(curseur.getFloat("consommation"));
            chargeLoc.setPrixConso(curseur.getFloat("prixConso"));
            chargeLoc.setLocationEau(curseur.getFloat("locationEau"));
            chargeLoc.setTotalChargeEau(curseur.getFloat("totalChargeEau"));
            chargeLoc.setMontantOrdureMenagere(curseur.getFloat("ordureMenagere"));
            chargeLoc.setMontantElectricite(curseur.getFloat("electricite"));
            chargeLoc.setMontantEntretien(curseur.getFloat("entretien"));
            chargeLoc.setTotalCharges(curseur.getFloat("totalCharge"));
            chargeLoc.setResteACharge(curseur.getFloat("resteACharge"));
            chargeLoc.setNouvelleProvision(curseur.getFloat("nouvelleProvision"));
            return chargeLoc;
        } else {
            throw new SQLException("Aucune donnée trouvé pour cette charge location");
        }
    }
}
