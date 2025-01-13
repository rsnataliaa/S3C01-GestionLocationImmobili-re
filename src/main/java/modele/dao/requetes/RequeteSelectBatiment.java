package modele.dao.requetes;

import modele.Batiment;

public class RequeteSelectBatiment extends Requete<Batiment> {

	public String requete() {
		return "SELECT * FROM SAE_Batiment";
	}	
}
