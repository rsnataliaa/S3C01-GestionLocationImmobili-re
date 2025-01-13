package modele.dao.requetes;

import modele.Garage;

public class RequeteSelectGarage extends Requete<Garage> {

	@Override
	public String requete() {
		return "SELECT * FROM SAE_Garage";
	}	
}
