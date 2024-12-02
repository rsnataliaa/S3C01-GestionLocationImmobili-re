package modele.dao.requetes;

import modele.ChargeBatiment;
public class RequeteSelectChargeBatiment extends Requete<ChargeBatiment> {
	@Override
	public String requete() {
		return "select * from ChargeBatiment";
	}	
}
