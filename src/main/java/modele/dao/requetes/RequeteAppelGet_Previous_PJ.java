package modele.dao.requetes;

import modele.ProtectionJuridique;

import java.sql.CallableStatement;
import java.sql.Date;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDate;

public class RequeteAppelGet_Previous_PJ extends Requete<Object> {

    @Override
    public String requete() {
        return "{? = call Get_Previous_PJ(?)}";
    }

    @Override
    public void parametres(CallableStatement csSt, Object noParams) {
        try {
            csSt.registerOutParameter(1, Types.VARCHAR);
            csSt.setDate(2, Date.valueOf(LocalDate.now()));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
