package modele.dao.requetes;

import modele.Assurance;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteCreateAssurance extends Requete<Assurance> {

    @Override
    public String requete() {
        return "INSERT INTO SAE_ASSURANCE (numContrat, Prime, quotiteJurisprudence, montantQuotite, total, " +
                    "augmentationTotal, DateAssurance, IDProtectionJuridique, IDBatiment, numContratPrec)" +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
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
            prSt.setFloat(4, assurance.getMontantQuotite());
            prSt.setFloat(5, assurance.getTotal());
            prSt.setFloat(6, assurance.getAugmentationTotal());
            prSt.setString(7, assurance.getDateContrat());
            prSt.setString(8, assurance.getProtectionJuridique().getIDProtectionJuridique());
            prSt.setString(9, assurance.getBatiment().getIDBatiment());
            prSt.setString(10, assurance.getAssurancePrec().getNumContrat());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
