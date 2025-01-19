package modele.dao.requetes;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;

public abstract class Requete<T> {

    public abstract String requete();

    public void parametres(PreparedStatement prSt, String... id) {
    }

    public void parametres(PreparedStatement prSt, T donnee) {
    }

    public void parametres(CallableStatement csSt, T donnee) {
    }

    public void parametres(CallableStatement csSt, T donnee, String... id) {
    }
}
