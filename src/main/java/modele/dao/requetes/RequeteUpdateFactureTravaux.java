package modele.dao.requetes;

import modele.FactureTravaux;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteUpdateFactureTravaux extends Requete<FactureTravaux> {

    @Override
    public String requete() {
        return "UPDATE SAE_FactureTravaux SET MontantTTC = ?, Entreprise = ?, NatureTravaux = ?, Reduction = ?, " +
                "   MontantNonDeductible = ?, montantADeclarer = ?, DatePayement = ?, NumDevis = ?, TravauxActifON = ?, IDBien = ?" +
                "   WHERE NumFacture = ?";
    }

    @Override
    public void parametres(PreparedStatement prSt, FactureTravaux facture) {
        if (facture == null) {
            throw new IllegalArgumentException("La factureTravaux ne peux être vide");
        }
        try {
            prSt.setFloat(1, facture.getMontantFacture());
            prSt.setString(2, facture.getEntreprise());
            prSt.setString(3, facture.getNatureTravaux());
            prSt.setFloat(4, facture.getReduction());
            prSt.setFloat(5, facture.getMontantNonDeductible());
            if (facture.getMontantADeclarer() != null) {
                prSt.setFloat(6, facture.getMontantADeclarer());
            } else {
                prSt.setNull(6, java.sql.Types.FLOAT);
            }
            prSt.setDate(7, Date.valueOf(facture.getDatePaiement()));
            prSt.setString(8, facture.getDevis().getNumDevis());
            if (facture.getTravauxActifON()) prSt.setString(9, "O");
            else prSt.setString(9, "N");
            prSt.setString(10, facture.getBien().getIDBien());
            prSt.setString(11, facture.getNumFacture());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}