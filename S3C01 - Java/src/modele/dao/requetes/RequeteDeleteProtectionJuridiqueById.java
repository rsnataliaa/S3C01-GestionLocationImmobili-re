package modele.dao.requetes;

import modele.ProtectionJuridique;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteDeleteProtectionJuridiqueById extends Requete<ProtectionJuridique> {

    @Override
    public String requete() {
        return "DELETE FROM SAE_ProtectionJuridique WHERE IDProtectionJuridique = ?";
    }

    @Override
    public void parametres(PreparedStatement prSt, ProtectionJuridique protectionJuridique) {
        if (protectionJuridique == null) {
            throw new IllegalArgumentException("La ProtectionJuridique ne peux être vide");
        }
        try {
            prSt.setString(1, protectionJuridique.getIDProtectionJuridique());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
