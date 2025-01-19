package modele.dao.requetes;

import modele.Assurance;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteUpdateAssurance extends Requete<Assurance> {

    @Override
    public String requete() {
        return "UPDATE SAE_Assurance SET Prime = ?, quotiteJurisprudence = ?, montantQuotite = ?, " +
                "total = ?, augmentationTotal = ?, DateAssurance = ?, IDProtectionJuridique = ?, " +
                "IDBatiment = ?, numContratPrec = ?, AssuranceActifON = ? WHERE numContrat = ?";
    }

    @Override
    public void parametres(PreparedStatement prSt, Assurance assurance) {
        if (assurance == null) {
            throw new IllegalArgumentException("L'assurance ne peux être vide");
        }
        try {
            prSt.setFloat(1, assurance.getPrime());
            prSt.setFloat(2, assurance.getQuotiteJurisprudence());
            if (assurance.getMontantQuotite() == null) {
                prSt.setNull(3, java.sql.Types.FLOAT);
            } else {
                prSt.setFloat(3, assurance.getMontantQuotite());
            }
            if (assurance.getTotal() == null) {
                prSt.setNull(4, java.sql.Types.FLOAT);
            } else {
                prSt.setFloat(4, assurance.getTotal());
            }
            if (assurance.getAugmentationTotal() == null) {
                prSt.setNull(5, java.sql.Types.FLOAT);
            } else {
                prSt.setFloat(5, assurance.getAugmentationTotal());
            }
            prSt.setDate(6, Date.valueOf(assurance.getDateContrat()));
            prSt.setString(7, assurance.getProtectionJuridique().getIDProtectionJuridique());
            prSt.setString(8, assurance.getBatiment().getIDBatiment());
            if (assurance.getAssurancePrec() == null) {
                prSt.setNull(9, java.sql.Types.VARCHAR);
            } else {
                prSt.setString(9, assurance.getAssurancePrec().getNumContrat());
            }
            if (assurance.getAssuranceActifON()) {
                prSt.setString(10, "O");
            } else {
                prSt.setString(10, "N");
            }
            prSt.setString(11, assurance.getNumContrat());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
