package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.*;

public class DaoCompteurEauBatiment extends DaoModele<CompteurEauBatiment> implements Dao<CompteurEauBatiment> {

    @Override
    public List<CompteurEauBatiment> findAll() throws SQLException {
        return find(new RequeteSelectCompteurEauBatiment());
    }

    @Override
    public void update(CompteurEauBatiment obj) throws SQLException {
        CompteurEauBatiment compteurEauBatiment = new DaoCompteurEauBatiment().findById(new RequeteSelectCompteurEauBatimentById(), obj.getNumCompteur());
        if (compteurEauBatiment != null) {
            try {
                miseAJour(new RequeteUpdateCompteurEauBatiment(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La CompteurEauBatiment ne doit pas être vide et doit exister dans la BD");
        }
    }

    @Override
    public void create(CompteurEauBatiment obj) throws SQLException {
        CompteurEauBatiment compteurEauBatiment = new DaoCompteurEauBatiment().findById(new RequeteSelectCompteurEauBatimentById(), obj.getNumCompteur());
        if (compteurEauBatiment == null) {
            try {
                miseAJour(new RequeteCreateCompteurEauBatiment(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La CompteurEauBatiment existe déjà dans la BD");
        }

    }

    @Override
    public void delete(CompteurEauBatiment obj) throws SQLException {
        CompteurEauBatiment compteurEauBatiment = new DaoCompteurEauBatiment().findById(new RequeteSelectCompteurEauBatimentById(), obj.getNumCompteur());
        if (compteurEauBatiment != null) {
            try {
                miseAJour(new RequeteDeleteCompteurEauBatimentByID(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La CompteurEauBatiment existe déjà dans la BD");
        }
    }

    @Override
    protected CompteurEauBatiment creerInstance(ResultSet curseur) throws SQLException {
        try {
            String Num = curseur.getString("NumCompteur");
            int indice = curseur.getInt("IndiceCompteur");
            Float MontantFacture = curseur.getFloat("MONTANTFACTURE");
            Float fixe = curseur.getFloat("PartieFixe");
            Float variable = curseur.getObject("PartieVariable", Float.class);
            String Date = String.valueOf(curseur.getDate("DateChargeEau"));
            String numCompteurPrec = curseur.getString("numCompteurPrec");
            ChargeBatiment chargeBatiment = new DaoChargeBatiment().findById(new RequeteSelectChargeBatimentById(), curseur.getString("IDChargeBatiment"));
            CompteurEauBatiment CptEauBat = new CompteurEauBatiment(Num, indice, MontantFacture, fixe, Date, numCompteurPrec, chargeBatiment);
            CptEauBat.setPartieVariable(variable);
            CptEauBat.setCEBBatActifON(curseur.getString("CEBBatActifON").equals("O"));
            return CptEauBat;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

}
