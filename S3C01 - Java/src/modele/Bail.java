package modele;

import java.util.Objects;

public class Bail {
	
	private String IDContrat;
	private double LoyerTTC;
	private double Caution;
	private int IndiceInitial;
	private String DateSignatureBail;
	private double ValeurProvisionInitiale;
	private String StatutBail;
	
	private String IDBien;
	
	
	public Bail(String ID, double Loyer, double Caution, int IndiceInit, String DateSignBail, double ValeurProvInit, String Statut, Bien bien) {
		this.IDContrat = ID;
		this.LoyerTTC = Loyer;
		this.Caution = Caution;
		this.IndiceInitial = IndiceInit;
		this.DateSignatureBail = DateSignBail;
		this.ValeurProvisionInitiale = ValeurProvInit;
		this.StatutBail = Statut;
		this.IDBien = bien.getIDBien();
	}
	
	public String getIDContrat() {
		return this.IDContrat;
	}
}
