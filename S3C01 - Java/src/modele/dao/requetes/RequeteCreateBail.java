package modele.dao.requetes;

import modele.Bail;
import modele.Batiment;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteCreateBail extends Requete<Bail> {

    @Override
    public String requete() {
        return "INSERT INTO SAE_Bail (IDContrat, LoyerTTC, CautionTTC, IndiceInitial, DateSignatureBail, " +
                "ValeurProvisionInitiale, StatutDuBail, IDBien) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
    }

    @Override
    public void parametres(PreparedStatement prSt, Bail bail) {
        if (bail == null) {
            throw new IllegalArgumentException("L'assurance ne peux être vide");
        }
        try {
            prSt.setString(1, bail.getIDContrat());
            prSt.setString(2, String.valueOf(bail.getLoyerTTC()));
            prSt.setString(3, String.valueOf(bail.getCaution()));
            prSt.setString(4, String.valueOf(bail.getIndiceInitial()));
            prSt.setString(5, bail.getDateSignatureBail());
            prSt.setString(6, String.valueOf(bail.getValeurProvisionInitiale()));
            prSt.setString(7, bail.getStatutBail());
            prSt.setString(8, bail.getBien().getIDBien());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
