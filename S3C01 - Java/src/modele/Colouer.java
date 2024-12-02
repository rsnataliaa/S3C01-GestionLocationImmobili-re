package modele;

import java.util.List;

public class Colouer {
	
	private String IDContratColoc;
	private String IDLocataire;
	
	private String DateDebutOccupation;
	private String DateFinOccupation;
	private double QuotiteLoyer;
	private double QuotiteProvision;
	private String DernierLoyerPaye;
	private double PaiementAEffectuer;
	private boolean PaiementAJour_ON;
	
	public Colouer(Colocation coloc, Locataire loc, String DateDebut, String DateFin, double Loyer,
			double Provision, String DernierLoyerPaye, double PaiementAFaire, boolean AJour) {
		this.IDContratColoc = coloc.getIDContratColoc();
		this.IDLocataire = loc.getIDLocataire();
		this.DateDebutOccupation = DateDebut;
		this.DateFinOccupation = DateFin;
		this.QuotiteLoyer = Loyer;
		this.QuotiteProvision = Provision;
		this.DernierLoyerPaye = DernierLoyerPaye;
		this.PaiementAEffectuer = PaiementAFaire;
		this.PaiementAJour_ON = AJour;
	}

}
