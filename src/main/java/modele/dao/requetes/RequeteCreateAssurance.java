package modele.dao.requetes;

import modele.Assurance;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteCreateAssurance extends Requete<Assurance> {

    @Override
    public String requete() {
        return "INSERT INTO SAE_ASSURANCE (numContrat, Prime, quotiteJurisprudence, montantQuotite, total, " +
                "augmentationTotal, DateAssurance, IDProtectionJuridique, IDBatiment, numContratPrec, AssuranceActifON) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
    }

    @Override
    public void parametres(PreparedStatement prSt, Assurance assurance) {
        if (assurance == null) {
            throw new IllegalArgumentException("L'assurance ne peux être vide");
        }
        try {
            prSt.setString(1, assurance.getNumContrat());
            prSt.setFloat(2, assurance.getPrime());
            prSt.setFloat(3, assurance.getQuotiteJurisprudence());
            if (assurance.getMontantQuotite() == null) {
                prSt.setNull(4, java.sql.Types.FLOAT);
            } else {
                prSt.setFloat(4, assurance.getMontantQuotite());
            }
            if (assurance.getTotal() == null) {
                prSt.setNull(5, java.sql.Types.FLOAT);
            } else {
                prSt.setFloat(5, assurance.getTotal());
            }
            if (assurance.getAugmentationTotal() == null) {
                prSt.setNull(6, java.sql.Types.FLOAT);
            } else {
                prSt.setFloat(6, assurance.getAugmentationTotal());
            }
            prSt.setDate(7, Date.valueOf(assurance.getDateContrat()));
            prSt.setString(8, assurance.getProtectionJuridique().getIDProtectionJuridique());
            prSt.setString(9, assurance.getBatiment().getIDBatiment());
            if (assurance.getAssurancePrec() == null) {
                prSt.setNull(10, java.sql.Types.VARCHAR);
            } else {
                prSt.setString(10, assurance.getAssurancePrec().getNumContrat());
            }
            if (assurance.getAssuranceActifON()) {
                prSt.setString(11, "O");
            } else {
                prSt.setString(11, "N");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
