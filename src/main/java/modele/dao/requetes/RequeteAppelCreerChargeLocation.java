package modele.dao.requetes;

public class RequeteAppelCreerChargeLocation extends Requete<Object> {

    @Override
    public String requete() {
        return "{call creerChargeLocation()}";
    }
}
