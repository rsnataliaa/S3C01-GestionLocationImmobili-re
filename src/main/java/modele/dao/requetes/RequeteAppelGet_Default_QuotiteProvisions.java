package modele.dao.requetes;

import modele.Provision;

import java.sql.CallableStatement;
import java.sql.SQLException;
import java.sql.Types;

public class RequeteAppelGet_Default_QuotiteProvisions extends Requete<Provision> {

    @Override
    public String requete() {
        return "{? = call Get_Default_QuotiteProvisions(?)}";
    }

    @Override
    public void parametres(CallableStatement csSt, Provision provision) {
        if (provision == null) {
            throw new IllegalArgumentException("Le paramètre ne peux être vide");
        }
        try {
            csSt.registerOutParameter(1, Types.NUMERIC);
            csSt.setString(2, provision.getBail().getIDContrat());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
