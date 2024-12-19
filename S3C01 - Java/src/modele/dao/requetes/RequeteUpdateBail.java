package modele.dao.requetes;

import modele.Bail;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteUpdateBail extends Requete<Bail> {

    @Override
    public String requete() {
        return "UPDATE SAE_Bail SET LoyerTTC = ? AND CautionTTC = ? AND IndiceInitial = ? AND DateSignatureBail = ? " +
                "AND ValeurProvisionInitiale = ? AND StatutDuBail = ? AND IDBien = ? WHERE IDContrat = ?)";
    }

    @Override
    public void parametres(PreparedStatement prSt, Bail bail) {
        if (bail == null) {
            throw new IllegalArgumentException("L'assurance ne peux être vide");
        }
        try {
            prSt.setString(1, String.valueOf(bail.getLoyerTTC()));
            prSt.setString(2, String.valueOf(bail.getCaution()));
            prSt.setString(3, String.valueOf(bail.getIndiceInitial()));
            prSt.setString(4, bail.getDateSignatureBail());
            prSt.setString(5, String.valueOf(bail.getValeurProvisionInitiale()));
            prSt.setString(6, bail.getStatutBail());
            prSt.setString(7, bail.getBien().getIDBien());
            prSt.setString(8, bail.getIDContrat());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
