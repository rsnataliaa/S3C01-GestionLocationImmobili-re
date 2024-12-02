package modele.dao.requetes;

import modele.Colocation;
public class RequeteSelectColocation extends Requete<Colocation> {
	@Override
	public String requete() {
		return "select * from Colocation";
	}	
}
