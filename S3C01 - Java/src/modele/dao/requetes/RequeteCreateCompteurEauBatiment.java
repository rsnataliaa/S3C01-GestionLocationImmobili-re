package modele.dao.requetes;

import modele.CompteurEauBatiment;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteCreateCompteurEauBatiment extends Requete<CompteurEauBatiment> {

    @Override
    public String requete() {
        return "INSERT INTO SAE_CompteurEauBatiment (NumCompteur, IndiceCompteur, MontantFacture, " +
                "   PartieFixe, partieVariable, DateChargeEau, numCompteurPrec, IDChargeBatiment)" +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
    }

    @Override
    public void parametres(PreparedStatement ps, CompteurEauBatiment compteur) {
        if (compteur == null) {
            throw new IllegalArgumentException("Le CompteurEauBatiment ne peux être vide");
        }
        try {
            ps.setString(1, compteur.getNumCompteur());
            ps.setInt(2, compteur.getIndiceCompteur());
            ps.setFloat(3, compteur.getFactureEau());
            ps.setFloat(4, compteur.getPartieFixe());
            if (compteur.getPartieVariable() == null) {
                ps.setNull(5, java.sql.Types.FLOAT);
            } else {
                ps.setFloat(5, compteur.getPartieVariable());
            }
            ps.setDate(6, Date.valueOf(compteur.getDateChargeEau()));
            if (compteur.getCompteurEauPrec() == null) {
                ps.setNull(7, java.sql.Types.FLOAT);
            } else {
                ps.setString(7, compteur.getIDCompteurEauPrec());
            }
            ps.setString(8, compteur.getChargeBatiment().getIDChargeBatiment());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
