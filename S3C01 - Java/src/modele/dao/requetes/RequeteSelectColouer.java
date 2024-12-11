package modele.dao.requetes;

import modele.Colouer;
public class RequeteSelectColouer extends Requete<Colouer> {
	@Override
	public String requete() {
		return "select * from Colouer";
	}	
}
