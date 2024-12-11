package modele.dao.requetes;

import modele.Bien;
public class RequeteSelectBien extends Requete<Bien> {
	@Override
	public String requete() {
		return "select * from Bien";
	}	
}
