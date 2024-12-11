package modele.dao.requetes;

import modele.Devis;
public class RequeteSelectDevis extends Requete<Devis> {
	@Override
	public String requete() {
		return "select * from Devis";
	}	
}
