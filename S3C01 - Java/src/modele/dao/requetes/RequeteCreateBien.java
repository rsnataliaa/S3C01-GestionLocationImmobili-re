package modele.dao.requetes;

import modele.Bien;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteCreateBien extends Requete<Bien> {

    @Override
    public String requete() {
        return "INSERT INTO SAE_Bien (IDBien, NumeroFiscal, Surface, StatutDuBien, ComplementAdresse, " +
                "IDBatiment, IDBienAssocier) VALUES (?, ?, ?, ?, ?, ?, ?)";
    }

    @Override
    public void parametres(PreparedStatement prSt, Bien bien) {
        if (bien == null) {
            throw new IllegalArgumentException("Le bien ne peux être vide");
        }
        try {
            prSt.setString(1, bien.getIDBien());
            prSt.setString(2, bien.getNumeroFiscal());
            prSt.setFloat(3, bien.getSurface());
            prSt.setString(4, bien.getStatutBien());
            prSt.setString(5, bien.getComplementAdresse());
            prSt.setString(6, bien.getBatiment().getIDBatiment());
            if (bien.getIDBienAssocie() == null) {
                prSt.setNull(7, java.sql.Types.VARCHAR);
            } else {
                prSt.setString(7, bien.getBienAssoscie().getIDBien());
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
