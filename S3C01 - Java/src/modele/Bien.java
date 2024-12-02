package modele;

public class Bien {
	
	private String IDBien;
	private String NumeroFiscal;
	private double Surface;
	private String StatutBien;
	
	private String IDBatiment;
	private String IDBienAssocie;
	
	
	public Bien(String ID, String NumFiscal, double Surface, String Statut, Batiment Bat, String IDBienAssocié) {
		this.IDBien = ID;
		this.NumeroFiscal = NumFiscal;
		this.Surface = Surface;
		this.StatutBien = Statut;
		this.IDBatiment = Bat.getIDBatiment();
		this.IDBienAssocie = IDBienAssocié;
	}
	
	public String getIDBien() {
		return this.IDBien;
	}

}
