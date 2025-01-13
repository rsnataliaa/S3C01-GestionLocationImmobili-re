package modele.dao.requetes;

import modele.Bail;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteUpdateBail extends Requete<Bail> {

    @Override
    public String requete() {
        return "UPDATE SAE_Bail SET LoyerTTC = ? , CautionTTC = ? , IndiceInitial = ? , DateSignatureBail = ? " +
                ", ValeurProvisionInitiale = ? , BailActifON = ? , IDBien = ? WHERE IDContrat = ?";
    }

    @Override
    public void parametres(PreparedStatement prSt, Bail bail) {
        if (bail == null) {
            throw new IllegalArgumentException("Le bail ne peux être vide");
        }
        try {
            prSt.setFloat(1, bail.getLoyerTTC());
            prSt.setFloat(2, bail.getCaution());
            prSt.setInt(3, bail.getIndiceInitial());
            prSt.setDate(4, Date.valueOf(bail.getDateSignatureBail()));
            prSt.setFloat(5, bail.getValeurProvisionInitiale());
            if (bail.getStatutBail()) {
                prSt.setString(6, "O");
            } else {
                prSt.setString(6, "N");
            }
            if (bail.getBien().getIDBien() == null) {
                prSt.setNull(7, java.sql.Types.VARCHAR);
            } else {
                prSt.setString(7, bail.getBien().getIDBien());
            }
            prSt.setString(8, bail.getIDContrat());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
