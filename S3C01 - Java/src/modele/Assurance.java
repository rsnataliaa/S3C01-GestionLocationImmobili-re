package modele;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Assurance {
	
	private String numContrat;
	private double Prime;
	private double quotiteJurisprudence;
	private double montantQuotité;
	private double total;
	private double augmentationTotale;
	private String dateContrat;
	
	private String IDProtectionJuridique;
	private String IDBatiment;
	private String IDAssurancePrec;
	
	
	public Assurance(String nContrat, double prime, ProtectionJuridique PJ, double quotiteJurisprudence, 
			String Date, Batiment BatimentAssocié, String nContratPrec) {
		this.numContrat = nContrat;
		this.Prime = prime;
		this.quotiteJurisprudence = quotiteJurisprudence;
		this.montantQuotité = PJ.getValeurPJ() * quotiteJurisprudence;
		this.total = prime + PJ.getValeurPJ() * quotiteJurisprudence;
		// this.augmentationTotale = ...
		this.dateContrat = Date;
		
		this.IDAssurancePrec = nContratPrec;
		this.IDBatiment = BatimentAssocié.getIDBatiment();
		this.IDProtectionJuridique = PJ.getIDProtectionJuridique();
	}
}