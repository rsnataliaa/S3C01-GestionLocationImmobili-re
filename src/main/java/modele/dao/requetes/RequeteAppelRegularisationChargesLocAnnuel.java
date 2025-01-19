package modele.dao.requetes;

import modele.ChargeLocation;

import java.sql.CallableStatement;
import java.sql.Date;
import java.sql.SQLException;
import java.sql.Types;

public class RequeteAppelRegularisationChargesLocAnnuel extends Requete<ChargeLocation> {

    @Override
    public String requete() {
        return "{? = call RegularisationChargesLocAnnuel(?, ?, ?, ?, ?)}";
    }

    @Override
<<<<<<< HEAD
    public void parametres(CallableStatement csSt, ChargeLocation chargeLocation, String... params) {
        if (chargeLocation == null || params.length != 2) {
=======
    public void parametres(CallableStatement csSt, ChargeLocation chargeLocation) {
        if (chargeLocation == null) {
>>>>>>> parent of ed5e060 (Test DaoFonctionsSQL OK!, seul UpdatePJ no pass)
            throw new IllegalArgumentException("Le paramètre ne peux être vide");
        }
        try {
            csSt.registerOutParameter(1, Types.INTEGER);
            csSt.setString(2, chargeLocation.getBail().getIDContrat());
            csSt.setString(3, chargeLocation.getIDChargeLocation());
            csSt.setDate(4, Date.valueOf(chargeLocation.getDateCharge()));
            csSt.setFloat(5, chargeLocation.getNouvelleProvision());
            csSt.setFloat(6, chargeLocation.getResteACharge());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
