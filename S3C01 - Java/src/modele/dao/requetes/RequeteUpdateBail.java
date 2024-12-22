package modele.dao.requetes;

import modele.Bail;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteUpdateBail extends Requete<Bail> {

    @Override
    public String requete() {
        return "UPDATE SAE_Bail SET LoyerTTC = ? AND CautionTTC = ? AND IndiceInitial = ? AND DateSignatureBail = ? " +
                "AND ValeurProvisionInitiale = ? AND StatutDuBail = ? AND IDBien = ? WHERE IDContrat = ?";
    }

    @Override
    public void parametres(PreparedStatement prSt, Bail bail) {
        if (bail == null) {
            throw new IllegalArgumentException("Le bail ne peux être vide");
        }
        try {
            prSt.setFloat(1, bail.getLoyerTTC());
            prSt.setFloat(2, bail.getCaution());
            prSt.setFloat(3, bail.getIndiceInitial());
            prSt.setString(4, bail.getDateSignatureBail());
            prSt.setFloat(5, bail.getValeurProvisionInitiale());
            prSt.setString(6, bail.getStatutBail());
            prSt.setString(7, bail.getBien().getIDBien());
            prSt.setString(8, bail.getIDContrat());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
