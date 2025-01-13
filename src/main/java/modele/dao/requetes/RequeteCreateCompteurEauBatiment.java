package modele.dao.requetes;

import modele.CompteurEauBatiment;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteCreateCompteurEauBatiment extends Requete<modele.CompteurEauBatiment> {
    @Override
    public String requete() {
        return "INSERT INTO SAE_CompteurEauBatiment (IndiceCompteur  , MONTANTFACTURE  , " +
                "   PartieFixe  , partieVariable  , DateChargeEau  , numCompteurPrec  , CEBBatActifON, IDChargeBatiment, NumCompteur )" +
                "VALUES ( ?, ?, ?, ?, ?, ?, ?, ?, ?)";
    }

    @Override
    public void parametres(PreparedStatement ps, CompteurEauBatiment compteur) {
        if (compteur == null) {
            throw new IllegalArgumentException("La ChargeLocation ne peux être vide");
        }
        try {
            ps.setInt(1, compteur.getIndiceCompteur());
            ps.setFloat(2, compteur.getMontantFactureEau());
            ps.setFloat(3, compteur.getPartieFixe());
            if (compteur.getPartieVariable() == null) {
                ps.setNull(4, java.sql.Types.FLOAT);
            } else {
                ps.setFloat(4, compteur.getPartieVariable());
            }
            ps.setDate(5, Date.valueOf(compteur.getDateChargeEau()));
            if (compteur.getnumCompteurEauPrec() == null) {
                ps.setNull(6, java.sql.Types.VARCHAR);
            } else {
                ps.setString(6, compteur.getnumCompteurEauPrec());
            }
            if (compteur.getCEBBatActifON()) ps.setString(7, "O");
            else ps.setString(7, "N");
            ps.setString(8, compteur.getChargeBatiment().getIDChargeBatiment());
            ps.setString(9, compteur.getNumCompteur());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
