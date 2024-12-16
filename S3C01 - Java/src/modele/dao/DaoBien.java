package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.Requete;
import modele.dao.requetes.RequeteSelectBatiment;
import modele.dao.requetes.RequeteSelectBien;

public class DaoBien extends DaoModele<Bien> implements Dao<Bien> {

    @Override
    public List<Bien> findAll() throws SQLException {
        return find(new RequeteSelectBien());
    }

    @Override
    public void update(Bien obj) throws SQLException {
        miseAJour(new RequeteSelectBien(), obj);
    }

    @Override
    public void create(Bien obj) {
    }

    @Override
    public void delete(Bien obj) throws SQLException {
    }

    @Override
    protected Bien creerInstance(ResultSet curseur) throws SQLException {
        if (curseur.next()) {
            String ID = curseur.getString("IDBien");
            String NumFiscal = curseur.getString("NumeroFiscal");
            String compAddr = curseur.getString("ComplementAdresse");
            float Surface = curseur.getFloat("Surface");
            String Statut = curseur.getString("StatutDuBien");
            Batiment Bat = new DaoBatiment().findById(new RequeteSelectBatiment(), curseur.getString("IDBatiment"));
            Bien BienAssocie = new DaoBien().findById(new RequeteSelectBien(), curseur.getString("IDBienAssocier"));

            return new Bien(ID, NumFiscal, Surface, Statut, compAddr, Bat, BienAssocie);
        } else {
            throw new SQLException("Aucune donnée trouvé pour ce bien");
        }
    }
}
