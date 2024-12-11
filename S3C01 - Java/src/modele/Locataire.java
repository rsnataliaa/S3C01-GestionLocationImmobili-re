package modele;

public class Locataire {

    private String IDLocataire;
    private String Nom;
    private String Prenom;
    private String Adresse;
    private String CodePostal;
    private String Ville;
    private String DateNaissance;
    private String NumTelephone;
    private String Email;
    private String LieuNaissance;
    private String Civilite;

    public Locataire(String IDLocataire, String nom, String prenom, String adresse, String codePostal, String ville,
                     String dateNaissance, String numTelephone, String email, String lieuNaissance, String civilite) {
        this.IDLocataire = IDLocataire;
        this.Nom = nom;
        this.Prenom = prenom;
        this.Adresse = adresse;
        this.CodePostal = codePostal;
        this.Ville = ville;
        this.DateNaissance = dateNaissance;
        this.NumTelephone = numTelephone;
        this.Email = email;
        this.LieuNaissance = lieuNaissance;
        this.Civilite = civilite;
    }

    public String getIDLocataire() {
        return this.IDLocataire;
    }
}
