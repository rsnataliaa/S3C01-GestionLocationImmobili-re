package modele.dao.requetes;

import modele.ChargeElecBatiment;

public class RequeteSelectChargeElecBatiment extends Requete<ChargeElecBatiment> {

	public String requete() {
		return "SELECT * FROM SAE_ChargeElecBatiment";
	}	
}
