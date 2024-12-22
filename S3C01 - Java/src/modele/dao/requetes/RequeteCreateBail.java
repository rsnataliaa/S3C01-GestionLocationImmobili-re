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
            throw new IllegalArgumentException("Le bail ne peux être vide");
        }
        try {
            prSt.setString(1, bail.getIDContrat());
            prSt.setFloat(2, bail.getLoyerTTC());
            prSt.setFloat(3, bail.getCaution());
            prSt.setInt(4, bail.getIndiceInitial());
            prSt.setString(5, bail.getDateSignatureBail());
            prSt.setFloat(6, bail.getValeurProvisionInitiale());
            prSt.setString(7, bail.getStatutBail());            // TODO peut être utiliser setDate() ?
            prSt.setString(8, bail.getBien().getIDBien());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
