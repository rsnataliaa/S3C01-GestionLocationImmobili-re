package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.Requete;
import modele.dao.requetes.RequeteSelectBail;
import modele.dao.requetes.RequeteSelectChargeBatiment;
import modele.dao.requetes.RequeteSelectChargeLocation;

public class DaoChargeLocation extends DaoModele<ChargeLocation> implements Dao<ChargeLocation> {

    @Override
    public List<ChargeLocation> findAll() throws SQLException {
        return find(new RequeteSelectChargeLocation());
    }

    @Override
    public void update(ChargeLocation obj) throws SQLException {
        miseAJour(new RequeteSelectChargeLocation(), obj);
    }

    @Override
    public void create(ChargeLocation obj) {
    }

    @Override
    public void delete(ChargeLocation obj) throws SQLException {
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
