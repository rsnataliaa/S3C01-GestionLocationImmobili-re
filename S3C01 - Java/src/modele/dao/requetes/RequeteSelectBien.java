package modele.dao.requetes;

import modele.Bien;

public class RequeteSelectBien extends Requete<Bien> {

	public String requete() {
		return "SELECT * FROM SAE_Bien";
	}	
}
