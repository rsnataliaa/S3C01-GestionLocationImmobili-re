package modele.dao.requetes;

import modele.Provision;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteUpdateProvision extends Requete<modele.Provision> {
    @Override
    public String requete() {
        return "UPDATE SAE_Provision SET ValeurProvision = ?, DebutProvision = ?,FinProvision = ?, statutProvision = ?, " +
                "IDContrat = ? WHERE IDProvision";
    }

    @Override
    public void parametres(PreparedStatement prSt, Provision provision) {
        if (provision == null) {
            throw new IllegalArgumentException("La provision ne peux être vide");
        }
        try {
            prSt.setFloat(1, provision.getValeurProvision());
            prSt.setDate(2, Date.valueOf(provision.getDebutProvision()));
            prSt.setDate(3, Date.valueOf(provision.getFinProvision()));
            prSt.setString(4, provision.getBail().getStatutBail());
            prSt.setString(4, provision.getBail().getIDContrat());
            prSt.setString(4, provision.getIDProvision());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
