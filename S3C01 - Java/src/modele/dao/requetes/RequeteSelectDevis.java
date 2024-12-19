package modele.dao.requetes;

import modele.Devis;

public class RequeteSelectDevis extends Requete<Devis> {

	@Override
	public String requete() {
		return "SELECT * FROM SAE_Devis";
	}	
}
