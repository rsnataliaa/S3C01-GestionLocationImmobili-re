package modele.dao.requetes;

import modele.Provision;

public class RequeteSelectProvision extends Requete<Provision> {

	@Override
	public String requete() {
		return "SELECT * FROM SAE_Provision";
	}	
}
