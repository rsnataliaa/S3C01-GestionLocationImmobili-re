package modele.dao.requetes;

import modele.Devis;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteCreateDevis extends Requete<Devis> {

    @Override
    public String requete() {
        return "INSERT INTO SAE_Devis (NumDevis, Entreprise, Montant, DateDevis, DescriptionTravaux) " +
                "   VALUES (?, ?, ?, ?, ?)";
    }

    @Override
    public void parametres(PreparedStatement prSt, Devis devis) {
        if (devis == null) {
            throw new IllegalArgumentException("Le devis ne peux être vide");
        }
        try {
            prSt.setString(1, devis.getNumDevis());
            prSt.setString(2, devis.getEntreprise());
            prSt.setFloat(3, devis.getMontant());
            prSt.setDate(4, Date.valueOf(devis.getDateDevis()));
            prSt.setString(5, devis.getDescription());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
