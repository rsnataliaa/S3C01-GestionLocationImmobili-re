package modele.dao.requetes;

import modele.ProtectionJuridique;

public class RequeteSelectProtectionJuridique extends Requete<ProtectionJuridique> {

	@Override
	public String requete() {
		return "SELECT * FROM SAE_ProtectionJuridique";
	}	
}
