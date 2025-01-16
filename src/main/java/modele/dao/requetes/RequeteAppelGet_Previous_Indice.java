package modele.dao.requetes;

import modele.Location;

import java.sql.CallableStatement;
import java.sql.Date;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDate;

public class RequeteAppelGet_Previous_Indice extends Requete<Location> {

    @Override
    public String requete() {
        return "{? = call Get_Previous_Indice(?, ?)}";
    }

    @Override
    public void parametres(CallableStatement csSt, Location loc) {
        if (loc == null) {
            throw new IllegalArgumentException("Le paramètre ne peux être vide");
        }
        try {
            csSt.registerOutParameter(1, Types.INTEGER);
            csSt.setString(2, loc.getIDContrat());
            csSt.setDate(3, Date.valueOf(String.valueOf(LocalDate.now())));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
