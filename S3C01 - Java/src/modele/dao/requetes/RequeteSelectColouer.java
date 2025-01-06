package modele.dao.requetes;

import modele.Colouer;

public class RequeteSelectColouer extends Requete<Colouer> {

	public String requete() {
		return "SELECT * FROM SAE_Colouer";
	}	
}
