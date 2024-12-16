package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.Requete;
import modele.dao.requetes.RequeteSelectBail;
import modele.dao.requetes.RequeteSelectColouer;

public class DaoColouer extends DaoModele<Colouer> implements Dao<Colouer> {

    @Override
    public List<Colouer> findAll() throws SQLException {
        return find(new RequeteSelectColouer());
    }

    @Override
    public void update(Colouer obj) throws SQLException {
        miseAJour(new RequeteSelectColouer(), obj);
    }

    @Override
    public void create(Colouer obj) {
    }

    @Override
    public void delete(Colouer obj) throws SQLException {
    }

    @Override
    protected Colouer creerInstance(ResultSet curseur) throws SQLException {
        if (curseur.next()) {
            Bail bail = new DaoBail().findById(new RequeteSelectBail(), curseur.getString("IDContrat"));
            String DateDebut = curseur.getDate("DateDebutOccupation").toString();
            String DateFin = curseur.getDate("DateFinOccupation").toString();
            float QuotiteLoyer = curseur.getFloat("QuotiteLoyer");
            float QuotiteProvisions = curseur.getFloat("QuotiteProvisions");
            String DernierLoyerPaye = curseur.getDate("DernierLoyerPayer").toString();
            float PaiementAEffectuer = curseur.getFloat("PaiementAEffectuer");
            boolean paiementsAJour = curseur.getBoolean("paiementsAJour");
            return new Colouer(bail, DateDebut, DateFin, QuotiteLoyer, QuotiteProvisions, DernierLoyerPaye, PaiementAEffectuer, paiementsAJour);

        } else {
            throw new SQLException("Aucune donnée trouvé pour ce bail");
        }
    }
}
