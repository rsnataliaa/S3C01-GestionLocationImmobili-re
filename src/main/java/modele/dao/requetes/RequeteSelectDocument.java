package modele.dao.requetes;

import modele.Document;

public class RequeteSelectDocument extends Requete<Document> {

	@Override
	public String requete() {
		return "SELECT * FROM SAE_Document";
	}	
}
