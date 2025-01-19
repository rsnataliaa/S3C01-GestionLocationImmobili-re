package modele.dao.requetes;

import java.sql.CallableStatement;
import java.sql.SQLException;
import java.sql.Types;

public class RequeteAppelCharges_Non_Recuperees extends Requete<Object> {

    @Override
    public String requete() {
        return "{? = call Charges_Non_Recuperees()}";
    }

    @Override
    public void parametres(CallableStatement csSt, Object pasDeParametres) {
        try {
            csSt.registerOutParameter(1, Types.NUMERIC);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
