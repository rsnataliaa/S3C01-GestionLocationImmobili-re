package modele.dao.requetes;

import modele.ChargeBatiment;

public class RequeteSelectChargeBatiment extends Requete<ChargeBatiment> {

	public String requete() {
		return "SELECT * FROM SAE_ChargeBatiment";
	}	
}
