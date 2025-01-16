package modele.dao.requetes;

import modele.Assurance;

import java.sql.CallableStatement;
import java.sql.Date;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDate;

public class RequeteAppelGet_Previous_Assurance extends Requete<Assurance> {

    @Override
    public String requete() {
        return "{? = call Get_Previous_Assurance(?, ?)}";
    }

    @Override
    public void parametres(CallableStatement csSt, Assurance assurance) {
        if (assurance == null) {
            throw new IllegalArgumentException("Le paramètre ne peux être vide");
        }
        try {
            csSt.registerOutParameter(1, Types.VARCHAR);
            csSt.setString(2, assurance.getBatiment().getIDBatiment());
            csSt.setDate(3, Date.valueOf(LocalDate.now()));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
