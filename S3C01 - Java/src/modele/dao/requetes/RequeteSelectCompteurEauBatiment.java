package modele.dao.requetes;

import modele.CompteurEauBatiment;

public class RequeteSelectCompteurEauBatiment extends Requete<CompteurEauBatiment> {

	@Override
	public String requete() {
		return "SELECT * FROM SAE_CompteurEauBatiment";
	}	
}
