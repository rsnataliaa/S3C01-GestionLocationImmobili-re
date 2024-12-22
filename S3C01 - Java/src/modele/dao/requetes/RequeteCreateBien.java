package modele.dao.requetes;

import modele.Bien;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteCreateBien extends Requete<Bien> {

    @Override
    public String requete() {
        return "INSERT INTO SAE_Bien (IDBien, NumeroFiscal, Surface, StatutDuBien, ComplementAdresse, " +
                "IDBatiment, IDBienAssocier) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
    }

    @Override
    public void parametres(PreparedStatement prSt, Bien bien) {
        if (bien == null) {
            throw new IllegalArgumentException("Le bâtiment ne peux être vide");
        }
        try {
            prSt.setString(1, bien.getIDBien());
            prSt.setString(2, bien.getNumeroFiscal());
            prSt.setString(3, String.valueOf(bien.getSurface()));
            prSt.setString(4, bien.getStatutBien());
            prSt.setString(5, bien.getComplementAdresse());
            prSt.setString(6, bien.getBatiment().getIDBatiment());
            prSt.setString(7, bien.getBienAssocie().getIDBien());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
