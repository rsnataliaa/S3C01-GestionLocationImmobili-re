package modele.dao.requetes;

import modele.Locataire;
import modele.Location;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteUpdateLocation extends Requete<modele.Location> {
    @Override
    public String requete() {
        return "UPDATE SAE_Location SET DateFinBail = ?, DernierLoyerPayer = ?, PaiementsAEffectuer = ?, paiementsAJour = ?, " +
                "   IDLocataire = ? WHERE IDContrat = ?";
    }

    @Override
    public void parametres(PreparedStatement prSt, Location location) {
        if (location == null) {
            throw new IllegalArgumentException("Le locataire ne peux être vide");
        }
        try {
            prSt.setDate(1, Date.valueOf(location.getDateFinBail()));
            prSt.setDate(2, Date.valueOf(location.getDateDernierLoyer()));
            prSt.setFloat(3, location.getPaiementAEffectuer());
            if (location.getPaiementAJour() == null) {
                prSt.setNull(4, java.sql.Types.CHAR);
            } else {
                if (location.getPaiementAJour()) {
                    prSt.setString(4, "O");
                } else {
                    prSt.setString(4, "N");
                }
            }
            prSt.setString(5, location.getLocataire().getIDLocataire());
            prSt.setString(6, location.getIDContrat());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
