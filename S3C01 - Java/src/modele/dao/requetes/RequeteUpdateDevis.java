package modele.dao.requetes;

import modele.Devis;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteUpdateDevis extends Requete<Devis> {

    @Override
    public String requete() {
        return "UPDATE SAE_Devis SET Entreprise = ?, Montant = ?, DateDevis = ?, DescriptionTravaux = ? " +
                "   WHERE NumDevis = ?";
    }

    @Override
    public void parametres(PreparedStatement prSt, Devis devis) {
        if (devis == null) {
            throw new IllegalArgumentException("Le devis ne peux être vide");
        }
        try {
            prSt.setString(1, devis.getEntreprise());
            prSt.setFloat(2, devis.getMontant());
            prSt.setDate(3, Date.valueOf(devis.getDateDevis()));
            prSt.setString(4, devis.getDescription());
            prSt.setString(5, devis.getNumDevis());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
