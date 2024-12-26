package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.Requete;
import modele.dao.requetes.RequeteSelectCompteurEauBatiment;

public class DaoCompteurEauBatiment extends DaoModele<CompteurEauBatiment> implements Dao<CompteurEauBatiment> {

    @Override
    public List<CompteurEauBatiment> findAll() throws SQLException {
        return find(new RequeteSelectCompteurEauBatiment());
    }

    @Override
    public void update(CompteurEauBatiment obj) throws SQLException {
        miseAJour(new RequeteSelectCompteurEauBatiment(), obj);
    }

    @Override
    public void create(CompteurEauBatiment obj) {
    }

    @Override
    public void delete(CompteurEauBatiment obj) throws SQLException {
    }

    @Override
    protected CompteurEauBatiment creerInstance(ResultSet curseur) throws SQLException {
        try {
            String Num = curseur.getString("NumCompteur");
            int indice = curseur.getInt("IndiceCompteur");
            String Facture = curseur.getString("FactureEau");
            float fixe = curseur.getFloat("PartieFixe");
            String Date = String.valueOf(curseur.getDate("DateCompteur"));
            String numCompteurPrec = curseur.getString("numCompteurPrec");
            CompteurEauBatiment CptEauBat = new CompteurEauBatiment(Num, indice, Facture, fixe, Date, numCompteurPrec);
            CptEauBat.setPartieVariable(curseur.getFloat("partieVariable"));
            return CptEauBat;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
