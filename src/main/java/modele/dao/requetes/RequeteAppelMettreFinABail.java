package modele.dao.requetes;

import modele.Bail;
import modele.Batiment;
import modele.ChargeLocation;
import modele.dao.DaoChargeLocation;
import modele.dao.DaoLocation;

import java.sql.CallableStatement;
import java.sql.SQLException;
import java.sql.Types;

public class RequeteAppelMettreFinABail extends Requete<Bail> {

    @Override
    public String requete() {
        return "{? = call mettreFinABail(?, ?, ?, ?)}";
    }

    @Override
    public void parametres(CallableStatement csSt, Bail bail) {
        if (bail == null) {
            throw new IllegalArgumentException("Le paramètre ne peux être vide");
        }
        try {
            csSt.registerOutParameter(1, Types.NUMERIC);
            csSt.setString(2, bail.getIDContrat());
            csSt.setString(3, new DaoChargeLocation().findById(new RequeteSelectChargeLocationByIdBail(),
                    bail.getIDContrat()).getIDChargeLocation());
            csSt.setFloat(4, new DaoChargeLocation().findById(new RequeteSelectChargeLocationByIdBail(),
                    bail.getIDContrat()).getResteACharge());
            csSt.setFloat(5, new DaoLocation().findById(new RequeteSelectLocationById(),
                    bail.getIDContrat()).getPaiementAEffectuer());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
