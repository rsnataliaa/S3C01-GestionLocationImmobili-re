package modele.dao.requetes;

import modele.Assurance;

public class RequeteSelectAssurance extends Requete<Assurance> {

    public String requete() {
        return "SELECT * FROM SAE_Assurance";
    }
}
