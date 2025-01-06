package modele.dao.requetes;

import modele.Bail;

public class RequeteSelectBail extends Requete<Bail> {

	public String requete() {
		return "SELECT * FROM SAE_Bail";
	}	
}
