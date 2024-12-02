package modele.dao.requetes;

import modele.ChargeLocation;
public class RequeteSelectChargeLocation extends Requete<ChargeLocation> {
	@Override
	public String requete() {
		return "select * from ChargeLocation";
	}	
}
