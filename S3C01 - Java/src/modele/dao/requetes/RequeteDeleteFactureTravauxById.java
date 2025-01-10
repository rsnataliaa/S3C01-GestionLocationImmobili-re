package modele.dao.requetes;

import modele.FactureTravaux;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteDeleteFactureTravauxById extends Requete<FactureTravaux> {

    @Override
    public String requete() {
        return "DELETE FROM SAE_FactureTravaux WHERE NumFacture = ?";
    }

    @Override
    public void parametres(PreparedStatement prSt, FactureTravaux facture) {
        if (facture == null) {
            throw new IllegalArgumentException("La factureTravaux ne peux être vide");
        }
        try {
            prSt.setString(1, facture.getNumFacture());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
