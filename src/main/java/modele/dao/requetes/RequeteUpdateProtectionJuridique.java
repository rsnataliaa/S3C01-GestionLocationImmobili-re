package modele.dao.requetes;

import modele.ProtectionJuridique;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteUpdateProtectionJuridique extends Requete<ProtectionJuridique> {

    @Override
    public String requete() {
        return "UPDATE SAE_ProtectionJuridique SET valeurPj = ?, nbLogements = ?, DatePJ = ?, augmentationPJ = ?, IDPJPrec = ?, PJActifON = ?" +
                "   WHERE IDProtectionJuridique = ?";
    }

    @Override
    public void parametres(PreparedStatement prSt, ProtectionJuridique protectionJuridique) {
        if (protectionJuridique == null) {
            throw new IllegalArgumentException("La ProtectionJuridique ne peux être vide");
        }
        try {
            prSt.setFloat(1, protectionJuridique.getValeurPJ());
            prSt.setInt(2, protectionJuridique.getNbProtectionJuridique());
            prSt.setDate(3, Date.valueOf(protectionJuridique.getDatePJ()));
            if (protectionJuridique.getAugmentationProtectionJuridique() == null) {
                prSt.setNull(4, java.sql.Types.FLOAT);
            } else {
                prSt.setFloat(4, protectionJuridique.getAugmentationProtectionJuridique());
            }
            if (protectionJuridique.getIDProtectionJuridiquePrecedente() == null) {
                prSt.setNull(5, java.sql.Types.VARCHAR);
            } else {
                prSt.setString(5, protectionJuridique.getIDProtectionJuridiquePrecedente());
            }
            if (protectionJuridique.getPJActifON()) {
                prSt.setString(6, "O");
            } else {
                prSt.setString(6, "N");
            }
            prSt.setString(7, protectionJuridique.getIDProtectionJuridique());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
