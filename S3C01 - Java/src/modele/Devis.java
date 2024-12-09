package modele;

public class Devis {

    private String NumFacture;
    private String Entreprise;
    private float Montant;
    private String DateDevis;
    private String Description;

    public Devis(String NumFacture, String Entreprise, float Montant, String DateDevis, String Description) {
        this.NumFacture = NumFacture;
        this.Entreprise = Entreprise;
        this.Montant = Montant;
        this.DateDevis = DateDevis;
        this.Description = Description;
    }

    public String getNumDevis() {
        return this.NumFacture;
    }

}
