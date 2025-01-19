package modele.dao.requetes;

import modele.Batiment;

import java.sql.CallableStatement;
import java.sql.Date;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDate;

public class RequeteAppelGet_Previous_NumCompteur extends Requete<Batiment> {

    @Override
    public String requete() {
        return "{? = call Get_Previous_NumCompteur(?, ?)}";
    }

    @Override
    public void parametres(CallableStatement csSt, Batiment bat) {
        if (bat == null) {
            throw new IllegalArgumentException("Le paramètre ne peux être vide");
        }
        try {
            csSt.registerOutParameter(1, Types.VARCHAR);
            csSt.setString(2, bat.getIDBatiment());
            csSt.setDate(3, Date.valueOf(LocalDate.now()));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
