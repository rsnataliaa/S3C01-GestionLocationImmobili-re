package modele.dao.requetes;

import modele.FactureTravaux;

public class RequeteSelectFactureTravaux extends Requete<FactureTravaux> {

	@Override
	public String requete() {
		return "SELECT * FROM SAE_FactureTravaux";
	}	
}
