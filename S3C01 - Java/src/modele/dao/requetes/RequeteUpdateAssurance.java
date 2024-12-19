package modele.dao.requetes;

import modele.Assurance;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteUpdateAssurance extends Requete<Assurance> {

    @Override
    public String requete() {
        return "UPDATE SAE_ASSURANCE SET Prime = ? AND quotiteJurisprudence = ? AND montantQuotite = ? " +
                "AND total = ? AND augmentationTotal = ? AND DateAssurance = ? AND IDProtectionJuridique = ? " +
                "AND IDBatiment = ? AND numContratPrec = ? WHERE numContrat = ?";
    }

    @Override
    public void parametres(PreparedStatement prSt, Assurance assurance) {
        if (assurance == null) {
            throw new IllegalArgumentException("L'assurance ne peux être vide");
        }
        try {
            prSt.setString(1, String.valueOf(assurance.getPrime()));
            prSt.setString(2, String.valueOf(assurance.getQuotiteJurisprudence()));
            prSt.setString(3, String.valueOf(assurance.getMontantQuotite()));
            prSt.setString(4, String.valueOf(assurance.getTotal()));
            prSt.setString(5, String.valueOf(assurance.getAugmentationTotal()));
            prSt.setString(6, assurance.getDateContrat());
            prSt.setString(7, assurance.getProtectionJuridique().getIDProtectionJuridique());
            prSt.setString(8, assurance.getBatiment().getIDBatiment());
            prSt.setString(9, assurance.getAssurancePrec().getNumContrat());
            prSt.setString(10, assurance.getNumContrat());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
