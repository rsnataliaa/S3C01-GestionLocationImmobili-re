package modele.dao.requetes;

<<<<<<< HEAD
import modele.Bail;
import modele.dao.DaoChargeLocation;
=======
import modele.ChargeLocation;
>>>>>>> parent of ed5e060 (Test DaoFonctionsSQL OK!, seul UpdatePJ no pass)
import modele.dao.DaoLocation;

import java.sql.CallableStatement;
import java.sql.SQLException;
import java.sql.Types;

public class RequeteAppelMettreFinABail extends Requete<ChargeLocation> {

    @Override
    public String requete() {
        return "";
    }

    @Override
    public void parametres(CallableStatement csSt, ChargeLocation chargeLocation) {
        if (chargeLocation == null) {
            throw new IllegalArgumentException("Le paramètre ne peux être vide");
        }
        try {
            csSt.registerOutParameter(1, Types.INTEGER);
            csSt.setString(2, chargeLocation.getBail().getIDContrat());
            csSt.setString(3, chargeLocation.getIDChargeLocation());
            csSt.setFloat(4, chargeLocation.getResteACharge());
            csSt.setFloat(5, new DaoLocation().findById(new RequeteSelectLocationById(),
                    chargeLocation.getBail().getIDContrat()).getPaiementAEffectuer());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
