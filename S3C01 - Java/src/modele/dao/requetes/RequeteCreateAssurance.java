package modele.dao.requetes;

import modele.Assurance;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteCreateAssurance extends Requete<Assurance> {

    @Override
    public String requete() {
        return "INSERT INTO ASSURANCE ('numContrat', 'Prime', 'quotiteJurisprudence', 'montantQuotite', 'total', " +
                    "'augmentationTotal', 'DateAssurance', 'IDProtectionJuridique', 'IDBatiment', 'numContratPrec')" +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
    }

    @Override
    public void parametres(PreparedStatement prSt, Assurance assurance) {
        if (assurance == null) {
            throw new IllegalArgumentException("L'assurance ne peux être vide");
        }
        try {
            prSt.setString(1, assurance.getNumContrat());
            prSt.setString(2, String.valueOf(assurance.getPrime()));
            prSt.setString(3, String.valueOf(assurance.getQuotiteJurisprudence()));
            prSt.setString(4, String.valueOf(assurance.getMontantQuotite()));
            prSt.setString(5, String.valueOf(assurance.getTotal()));
            prSt.setString(6, String.valueOf(assurance.getAugmentationTotal()));
            prSt.setString(7, assurance.getDateContrat());
            prSt.setString(8, assurance.getProtectionJuridique().getIDProtectionJuridique());
            prSt.setString(9, assurance.getBatiment().getIDBatiment());
            prSt.setString(10, assurance.getAssurancePrec().getNumContrat());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
