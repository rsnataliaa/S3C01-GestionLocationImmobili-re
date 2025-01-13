package modele.dao.requetes;

import modele.Colocation;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteUpdateColocation extends Requete<Colocation> {

    @Override
    public String requete() {
        return "UPDATE SAE_Colocation SET NbMaxColocataire = ?, nbActuelColocataire = ?" +
                "   WHERE IDContrat = ?";
    }

    @Override
    public void parametres(PreparedStatement prSt, Colocation colocation) {
        if (colocation == null) {
            throw new IllegalArgumentException("La colocation ne peux être vide");
        }
        try {
            prSt.setString(1, colocation.getIDContrat());
            prSt.setInt(2, colocation.getNbMaxColocataires());
            prSt.setInt(3, colocation.getNbColocatairesActuel());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
