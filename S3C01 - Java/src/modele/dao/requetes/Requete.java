package modele.dao.requetes;

import modele.Batiment;

import java.sql.PreparedStatement;

public abstract class Requete<T> {

    public abstract String requete();

    public void parametres(PreparedStatement prSt, String... id) {
    }

    public void parametres(PreparedStatement prSt, T donnee) {
    }
}
