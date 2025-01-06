package modele.dao.requetes;

import modele.ChargeBatiment;
import modele.Location;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteCreateLocation extends Requete<Location> {
    @Override
    public String requete() {
        return "INSERT INTO SAE_Location (IDContrat, DateFinBail, DernierLoyerPayer, " +
                "   PaiementsAEffectuer, paiementsAJour, IDLocataire) " +
                "   VALUES (?, ?, ?, ?, ?, ?, ?)";
    }

    @Override
    public void parametres(PreparedStatement prSt, Location location) {
        if (location == null) {
            throw new IllegalArgumentException("La Location ne peux être vide");
        }
        try {
            prSt.setString(1, location.getIDContrat());
            prSt.setDate(2, Date.valueOf(location.getDateFinBail()));
            prSt.setDate(3, Date.valueOf(location.getDateDernierLoyer()));
            prSt.setFloat(4, location.getPaiementAEffectuer());
            if (location.getPaiementAJour() == true) {
                prSt.setString(5, "O");
            } else {
                prSt.setString(5, "N");
            }
            prSt.setString(6, location.getIDContrat());
        }  catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
