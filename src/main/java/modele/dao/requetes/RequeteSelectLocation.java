package modele.dao.requetes;

import modele.Location;

public class RequeteSelectLocation extends Requete<Location> {

	@Override
	public String requete() {
		return "SELECT * FROM SAE_Location";
	}	
}
