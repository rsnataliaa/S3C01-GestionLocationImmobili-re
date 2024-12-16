package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.Requete;
import modele.dao.requetes.RequeteSelectBatiment;
import modele.dao.requetes.RequeteSelectBien;
import modele.dao.requetes.RequeteSelectGarage;

public class DaoGarage extends DaoModele<Garage> implements Dao<Garage> {

    @Override
    public List<Garage> findAll() throws SQLException {
        return find(new RequeteSelectGarage());
    }

    @Override
    public void update(Garage obj) throws SQLException {
        miseAJour(new RequeteSelectGarage(), obj);
    }

    @Override
    public void create(Garage obj) {
    }

    @Override
    public void delete(Garage obj) throws SQLException {
    }

    @Override
    protected Garage creerInstance(ResultSet curseur) throws SQLException {
        if (curseur.next()) {
            String ID = curseur.getString("IDBien");
            String NumFiscal = curseur.getString("NumeroFiscal");
            float Surface = curseur.getFloat("Surface");
            String Statut = curseur.getString("StatutDuBien");
            String compAddr = curseur.getString("ComplementAdresse");
            Batiment Bat = new DaoBatiment().findById(new RequeteSelectBatiment(), curseur.getString("IDBatiment"));
            Bien BienAssocie = new DaoBien().findById(new RequeteSelectBien(), curseur.getString("IDBienAssocier"));
            String acces = curseur.getString("Acces");

            return new Garage(ID, NumFiscal, Surface, Statut, compAddr, Bat, BienAssocie, acces);
        } else {
            throw new SQLException("Aucune donnée trouvée pour le garage");
        }
    }
}
