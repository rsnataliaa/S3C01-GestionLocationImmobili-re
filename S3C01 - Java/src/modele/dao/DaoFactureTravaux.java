package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.Requete;
import modele.dao.requetes.RequeteSelectBien;
import modele.dao.requetes.RequeteSelectDevis;
import modele.dao.requetes.RequeteSelectFactureTravaux;

public class DaoFactureTravaux extends DaoModele<FactureTravaux> implements Dao<FactureTravaux> {

    @Override
    public List<FactureTravaux> findAll() throws SQLException {
        return find(new RequeteSelectFactureTravaux());
    }

    @Override
    public void update(FactureTravaux obj) throws SQLException {
        miseAJour(new RequeteSelectFactureTravaux(), obj);
    }

    @Override
    public void create(FactureTravaux obj) {
    }

    @Override
    public void delete(FactureTravaux obj) throws SQLException {
    }

    @Override
    protected FactureTravaux creerInstance(ResultSet curseur) throws SQLException {
        if (curseur.next()) {
            String Num = curseur.getString("NumFacture");
            float Montant = curseur.getFloat("MontantTTC");
            String Entreprise = curseur.getString("Entreprise");
            String NatureTravaux = curseur.getString("NatureTravaux");
            float MontantNonDeductible = curseur.getFloat("MontantNonDeductible");
            float Reduction = curseur.getFloat("Reduction");
            String DatePaiement = String.valueOf(curseur.getString("DatePayement"));
            Devis devis = new DaoDevis().findById(new RequeteSelectDevis(), curseur.getString("NumDevis"));
            Bien bien = new DaoBien().findById(new RequeteSelectBien(), curseur.getString("IDBien"));

            FactureTravaux FT = new FactureTravaux(Num, Montant, Entreprise, NatureTravaux, MontantNonDeductible, Reduction, DatePaiement, devis, bien);
            FT.setMontantADeclarer(curseur.getFloat("montantADeclarer"));

            return FT;
        } else {
            throw new SQLException("Aucune donné trouvée pour la facture travaux");
        }
    }
}
