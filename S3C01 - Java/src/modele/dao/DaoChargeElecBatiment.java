package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.*;

public class DaoChargeElecBatiment extends DaoModele<ChargeElecBatiment> implements Dao<ChargeElecBatiment> {

    @Override
    public List<ChargeElecBatiment> findAll() throws SQLException {
        return find(new RequeteSelectChargeElecBatiment());
    }

    @Override
    public void update(ChargeElecBatiment obj) throws SQLException {
        ChargeElecBatiment chargeElecBatiment = new DaoChargeElecBatiment().findById(new RequeteSelectChargeElecBatimentById(), obj.getIDChargeElecBatiment());
        if (chargeElecBatiment != null) {
            try {
                miseAJour(new RequeteUpdateChargeElecBatiment(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La ChargeElecBatiment ne doit pas être vide et doit exister dans la BD");
        }
    }

    @Override
    public void create(ChargeElecBatiment obj) throws SQLException {
        ChargeElecBatiment chargeElecBatiment = new DaoChargeElecBatiment().findById(new RequeteSelectChargeElecBatimentById(), obj.getIDChargeElecBatiment());
        if (chargeElecBatiment == null) {
            try {
                miseAJour(new RequeteCreateChargeElecBatiment(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La ChargeElecBatiment existe déjà dans la BD");
        }
    }

    @Override
    public void delete(ChargeElecBatiment obj) throws SQLException {
        ChargeElecBatiment chargeElecBatiment = new DaoChargeElecBatiment().findById(new RequeteSelectChargeElecBatimentById(), obj.getIDChargeElecBatiment());
        if (chargeElecBatiment != null) {
            try {
                miseAJour(new RequeteDeleteChargeElecBatimentById(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La ChargeElecBatiment ne doit pas être vide et doit exister dans la BD");
        }
    }

    @Override
    protected ChargeElecBatiment creerInstance(ResultSet curseur) throws SQLException {
        if (curseur.next()) {
            String id = curseur.getString("IDChargeElec");
            String moisCharge = curseur.getString("MoisCharge");
            float valeurCharge = curseur.getFloat("ValeurCharge");
            ChargeBatiment ChargeBatiment = new DaoChargeBatiment().findById(new RequeteSelectChargeBatimentById(), curseur.getString("IDIDChargeBatiment"));

            return new ChargeElecBatiment(id, moisCharge, valeurCharge, ChargeBatiment);
        } else {
            throw new SQLException("Aucune donnée pour la Charge Electric Bâtiment");
        }
    }
}
