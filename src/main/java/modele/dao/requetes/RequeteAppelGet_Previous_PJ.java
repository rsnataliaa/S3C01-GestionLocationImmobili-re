package modele.dao.requetes;

import java.sql.CallableStatement;
import java.sql.Date;
import java.sql.SQLException;
import java.sql.Types;

public class RequeteAppelGet_Previous_PJ extends Requete<String> {

    @Override
    public String requete() {
        return "{? = call Get_Previous_PJ(?)}";
    }

    @Override
    public void parametres(CallableStatement csSt, String string) {
        if (string == null) {
            throw new IllegalArgumentException("Le paramètre ne peux être vide");
        }
        try {
            csSt.registerOutParameter(1, Types.VARCHAR);
            csSt.setDate(2, Date.valueOf(string));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
