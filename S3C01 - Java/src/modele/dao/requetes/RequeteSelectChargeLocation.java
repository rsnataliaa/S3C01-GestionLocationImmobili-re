package modele.dao.requetes;

import modele.ChargeLocation;

public class RequeteSelectChargeLocation extends Requete<ChargeLocation> {

	public String requete() {
		return "SELECT * FROM SAE_ChargeLocation";
	}	
}
