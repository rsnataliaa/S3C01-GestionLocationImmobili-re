package modele.dao.requetes;

import modele.FactureTravaux;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteCreateFactureTravaux extends Requete<FactureTravaux> {

    @Override
    public String requete() {
        return "INSERT INTO SAE_FactureTravaux (NumFacture, MontantTTC, Entreprise, NatureTravaux, " +
                "   Reduction, MontantNonDeductible, montantADeclarer, DatePayement, NumDevis, TravauxActifON, IDBien) " +
                "   VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
    }

    @Override
    public void parametres(PreparedStatement prSt, FactureTravaux factureTravaux) {
        if (factureTravaux == null) {
            throw new IllegalArgumentException("La factureTravaux ne peux être vide");
        }
        try {
            prSt.setString(1, factureTravaux.getNumFacture());
            prSt.setFloat(2, factureTravaux.getMontantFacture());
            prSt.setString(3, factureTravaux.getEntreprise());
            prSt.setString(4, factureTravaux.getNatureTravaux());
            prSt.setFloat(5, factureTravaux.getReduction());
            prSt.setFloat(6, factureTravaux.getMontantNonDeductible());
            if (factureTravaux.getMontantADeclarer() == null) {
                prSt.setNull(7, java.sql.Types.FLOAT);
            } else {
                prSt.setFloat(7, factureTravaux.getMontantADeclarer());
            }
            prSt.setDate(8, Date.valueOf(factureTravaux.getDatePaiement()));
            prSt.setString(9, factureTravaux.getDevis().getNumDevis());
            if (factureTravaux.getTravauxActifON()) prSt.setString(10, "O");
            else prSt.setString(10, "N");
            prSt.setString(11, factureTravaux.getBien().getIDBien());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
