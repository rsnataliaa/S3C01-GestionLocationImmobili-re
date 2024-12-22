package modele.dao.requetes;

import modele.Bien;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteUpdateBien extends Requete<Bien> {

    @Override
    public String requete() {
        return "UPDATE SAE_Bien SET NumeroFiscal = ? AND Surface = ? AND ComplementAdresse = ? AND StatutDuBien = ? " +
                "   AND IDBatiment = ? AND IDBienAssocier = ? WHERE IDBien = ?)";
    }

    @Override
    public void parametres(PreparedStatement prSt, Bien bien) {
        if (bien == null) {
            throw new IllegalArgumentException("Le bien ne peux être vide");
        }
        try {
            prSt.setString(1, bien.getNumeroFiscal());
            prSt.setString(2, String.valueOf(bien.getSurface()));
            prSt.setString(3, bien.getComplementAdresse());
            prSt.setString(4, bien.getStatutBien());
            prSt.setString(5, bien.getBatiment().getIDBatiment());
            prSt.setString(6, bien.getBienAssocie().getIDBien());
            prSt.setString(7, bien.getIDBien());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
