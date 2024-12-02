package modele.dao.requetes;

import modele.Provision;
public class RequeteSelectProvision extends Requete<Provision> {
	@Override
	public String requete() {
		return "select * from Provision";
	}	
}
