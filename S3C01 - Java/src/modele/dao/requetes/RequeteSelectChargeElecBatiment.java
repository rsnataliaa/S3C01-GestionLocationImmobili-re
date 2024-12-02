package modele.dao.requetes;

import modele.ChargeElecBatiment;
public class RequeteSelectChargeElecBatiment extends Requete<ChargeElecBatiment> {
	@Override
	public String requete() {
		return "select * from ChargeElecBatiment";
	}	
}
