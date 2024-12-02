package modele;

import java.util.ArrayList;
import java.util.List;

public class Colocation extends Bail {
	
	private int NbMaxColocataires;
	private int NbColocatairesActuel;
	
	
	public Colocation(String ID, double Loyer, double Caution, int IndiceInit, String DateSignBail,
			double ValeurProvInit, String Statut, Bien bien, int nbMaxColoc, int nbColocActu) {
		super(ID, Loyer, Caution, IndiceInit, DateSignBail, ValeurProvInit, Statut, bien);
		this.NbMaxColocataires = nbMaxColoc;
		this.NbColocatairesActuel = nbColocActu;
	}
	
	public String getIDContratColoc() {
		return this.getIDContrat();
	}
}
