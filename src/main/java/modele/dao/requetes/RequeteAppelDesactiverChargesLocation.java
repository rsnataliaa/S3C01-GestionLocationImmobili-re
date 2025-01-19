package modele.dao.requetes;

public class RequeteAppelDesactiverChargesLocation extends Requete<Object> {

    @Override
    public String requete() {
        return "{call desactiverChargesLocation()}";
    }
}
