package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.*;

public class DaoFactureTravaux extends DaoModele<FactureTravaux> implements Dao<FactureTravaux> {

    @Override
    public List<FactureTravaux> findAll() throws SQLException {
        return find(new RequeteSelectFactureTravaux());
    }

    @Override
    public void update(FactureTravaux obj) throws SQLException {
        FactureTravaux factureTravaux = new DaoFactureTravaux().findById(new RequeteSelectFactureTravauxById(), obj.getNumFacture());
        if (factureTravaux != null) {
            try {
                miseAJour(new RequeteUpdateFactureTravaux(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La factureTravaux ne doit pas être vide et doit exister dans la BD");
        }
    }

    @Override
    public void create(FactureTravaux obj) throws SQLException {
        FactureTravaux factureTravaux = new DaoFactureTravaux().findById(new RequeteSelectFactureTravauxById(), obj.getNumFacture());
        if (factureTravaux == null) {
            try {
                miseAJour(new RequeteCreateFactureTravaux(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La FactureTravaux existe déjà dans la BD");
        }
    }

    @Override
    public void delete(FactureTravaux obj) throws SQLException {
        FactureTravaux factureTravaux = new DaoFactureTravaux().findById(new RequeteSelectFactureTravauxById(), obj.getNumFacture());
        if (factureTravaux != null) {
            try {
                miseAJour(new RequeteDeleteFactureTravauxById(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("La factureTravaux ne doit pas être vide et doit exister dans la BD");
        }
    }

    @Override
    protected FactureTravaux creerInstance(ResultSet curseur) throws SQLException {
        try {
            String Num = curseur.getString("NumFacture");
            float Montant = curseur.getFloat("MontantTTC");
            String NatureTravaux = curseur.getString("NatureTravaux");
            float MontantNonDeductible = curseur.getFloat("MontantNonDeductible");
            float Reduction = curseur.getFloat("Reduction");
            String DatePaiement = String.valueOf(curseur.getString("DatePayement")).replaceFirst(" 00:00:00","");
            Devis devis = new DaoDevis().findById(new RequeteSelectDevisById(), curseur.getString("NumDevis"));
            Bien bien = new DaoBien().findById(new RequeteSelectBienById(), curseur.getString("IDBien"));

            FactureTravaux FT = new FactureTravaux(Num, Montant, NatureTravaux, MontantNonDeductible, Reduction, DatePaiement, devis, bien);
            FT.setMontantADeclarer(curseur.getObject("montantADeclarer", Float.class));
            FT.setTravauxActifON(curseur.getString("TravauxActifON").equals("O"));

            return FT;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
