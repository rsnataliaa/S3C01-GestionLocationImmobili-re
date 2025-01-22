package modele;

import java.util.Objects;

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

    public void setIDLocataire(final String IDLocataire) {
        this.IDLocataire = IDLocataire;
    }

    public String getNom() {
        return this.Nom;
    }

    public void setNom(final String nom) {
        this.Nom = nom;
    }

    public String getPrenom() {
        return this.Prenom;
    }

    public void setPrenom(final String prenom) {
        this.Prenom = prenom;
    }

    public String getAdresse() {
        return this.Adresse;
    }

    public void setAdresse(final String adresse) {
        this.Adresse = adresse;
    }

    public String getCodePostal() {
        return this.CodePostal;
    }

    public void setCodePostal(final String codePostal) {
        this.CodePostal = codePostal;
    }

    public String getVille() {
        return this.Ville;
    }

    public void setVille(final String ville) {
        this.Ville = ville;
    }

    public String getDateNaissance() {
        return this.DateNaissance;
    }

    public void setDateNaissance(final String dateNaissance) {
        this.DateNaissance = dateNaissance;
    }

    public String getNumTelephone() {
        return this.NumTelephone;
    }

    public void setNumTelephone(final String numTelephone) {
        this.NumTelephone = numTelephone;
    }

    public String getEmail() {
        return this.Email;
    }

    public void setEmail(final String email) {
        this.Email = email;
    }

    public String getLieuNaissance() {
        return this.LieuNaissance;
    }

    public void setLieuNaissance(final String lieuNaissance) {
        this.LieuNaissance = lieuNaissance;
    }

    public String getCivilite() {
        return this.Civilite;
    }

    public void setCivilite(final String civilite) {
        this.Civilite = civilite;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Locataire locataire = (Locataire) o;
        return Objects.equals(IDLocataire, locataire.IDLocataire) &&
                Objects.equals(Nom, locataire.Nom) &&
                Objects.equals(Prenom, locataire.Prenom) &&
                Objects.equals(Adresse, locataire.Adresse) &&
                Objects.equals(CodePostal, locataire.CodePostal) &&
                Objects.equals(Ville, locataire.Ville) &&
                Objects.equals(DateNaissance, locataire.DateNaissance) &&
                Objects.equals(NumTelephone, locataire.NumTelephone) &&
                Objects.equals(Email, locataire.Email) &&
                Objects.equals(LieuNaissance, locataire.LieuNaissance) &&
                Objects.equals(Civilite, locataire.Civilite);
    }

    @Override
    public int hashCode() {
        return Objects.hash(IDLocataire, Nom, Prenom, Adresse, CodePostal, Ville, DateNaissance,
                NumTelephone, Email, LieuNaissance, Civilite);
    }

    @Override
    public String toString() {
        return "Locataire{" +
                "IDLocataire='" + IDLocataire + '\'' +
                ", Nom='" + Nom + '\'' +
                ", Prenom='" + Prenom + '\'' +
                ", Adresse='" + Adresse + '\'' +
                ", CodePostal='" + CodePostal + '\'' +
                ", Ville='" + Ville + '\'' +
                ", DateNaissance='" + DateNaissance + '\'' +
                ", NumTelephone='" + NumTelephone + '\'' +
                ", Email='" + Email + '\'' +
                ", LieuNaissance='" + LieuNaissance + '\'' +
                ", Civilite='" + Civilite + '\'' +
                '}';
    }
}
