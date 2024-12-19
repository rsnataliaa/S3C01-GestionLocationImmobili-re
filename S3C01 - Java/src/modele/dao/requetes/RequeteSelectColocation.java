package modele.dao.requetes;

import modele.Colocation;

public class RequeteSelectColocation extends Requete<Colocation> {

	public String requete() {
		return "SELECT * FROM SAE_Colocation";
	}	
}
