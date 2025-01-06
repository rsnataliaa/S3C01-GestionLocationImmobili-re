package modele.dao.requetes;

import modele.ProtectionJuridique;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteCreateProtectionJuridique extends Requete<ProtectionJuridique> {

    @Override
    public String requete() {
        return "INSERT INTO SAE_ProtectionJuridique (IDProtectionJuridique, valeurPJ, nbLogements, DatePJ, augmentationPJ, IDPJPrec) " +
                "   VALUES (?, ?, ?, ?, ?, ?)";
    }

    @Override
    public void parametres(PreparedStatement prSt, ProtectionJuridique protectionJuridique) {
        if (protectionJuridique == null) {
            throw new IllegalArgumentException("La ProtectionJuridique ne peux être vide");
        }
        try {
            prSt.setString(1, protectionJuridique.getIDProtectionJuridique());
            prSt.setFloat(2, protectionJuridique.getValeurPJ());
            prSt.setInt(3, protectionJuridique.getNbProtectionJuridique());
            prSt.setDate(4, Date.valueOf(protectionJuridique.getDatePJ()));
            if (protectionJuridique.getAugmentationProtectionJuridique() == null) {
                prSt.setNull(5, java.sql.Types.FLOAT);
            } else {
                prSt.setFloat(5, protectionJuridique.getAugmentationProtectionJuridique());
            }
            if (protectionJuridique.getIDProtectionJuridiquePrecedente() == null) {
                prSt.setNull(6, java.sql.Types.VARCHAR);
            } else {
                prSt.setString(6, protectionJuridique.getProtectionJuridiquePrec().getIDProtectionJuridique());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
