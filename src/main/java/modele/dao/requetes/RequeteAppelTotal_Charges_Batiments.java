package modele.dao.requetes;

import java.sql.CallableStatement;
import java.sql.SQLException;
import java.sql.Types;

public class RequeteAppelTotal_Charges_Batiments extends Requete<Object> {

    @Override
    public String requete() {
        return "{? = call Total_Charges_Batiments()}";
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
