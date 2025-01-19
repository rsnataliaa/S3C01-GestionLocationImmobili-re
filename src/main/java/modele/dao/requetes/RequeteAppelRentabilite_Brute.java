package modele.dao.requetes;

import java.sql.CallableStatement;
import java.sql.SQLException;
import java.sql.Types;

public class RequeteAppelRentabilite_Brute extends Requete<Object> {

    @Override
    public String requete() {
        return "{? = call Rentabilite_Brute()}";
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
