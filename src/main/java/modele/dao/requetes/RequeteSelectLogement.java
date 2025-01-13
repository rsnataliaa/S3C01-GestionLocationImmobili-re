package modele.dao.requetes;

import modele.Logement;

public class RequeteSelectLogement extends Requete<Logement> {

	@Override
	public String requete() {
		return "SELECT * FROM SAE_Logement";
	}	
}
