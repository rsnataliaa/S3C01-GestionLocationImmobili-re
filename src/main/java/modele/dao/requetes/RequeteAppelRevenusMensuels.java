package modele.dao.requetes;

import java.sql.CallableStatement;
import java.sql.Types;

public class RequeteAppelRevenusMensuels extends Requete<Object> {

    @Override
    public String requete() {
        return "{? = call revenusMensuels()}";
    }

    @Override
    public void parametres(CallableStatement csSt, Object pasDeParametres) {
        try {
            csSt.registerOutParameter(1, Types.NUMERIC);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
