package modele.dao.requetes;

import modele.Location;

public class RequeteSelectLocationBail extends Requete<Location> {

    @Override
    public String requete() {
        return "SELECT * FROM SAE_Location JOIN SAE_Bail ON SAE_Location.IDContrat = SAE_Bail.IDContrat";
    }
}
