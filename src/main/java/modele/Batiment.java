package modele;

import java.util.Objects;

public class Batiment {

    private String IDBatiment;
    private String Adresse;
    private String codePostal;
    private String Ville;
    private String DateConstruction;
    private Boolean BatActifON;


    public Batiment(String ID, String Adresse, String CodePostal, String Ville, String Date) {
        this.IDBatiment = ID;
        this.Adresse = Adresse;
        this.codePostal = CodePostal;
        this.Ville = Ville;
        this.DateConstruction = Date;
        this.BatActifON = false;
    }

    public Boolean getBatActifON() {
        return this.BatActifON;
    }

    public void setBatActifON(Boolean batActifON) {
        this.BatActifON = batActifON;
    }

    public String getIDBatiment() {
        return this.IDBatiment;
    }

    public String getAdresse() {
        return this.Adresse;
    }

    public String getCodePostal() {
        return this.codePostal;
    }

    public String getVille() {
        return this.Ville;
    }

    public String getDateConstruction() {
        return this.DateConstruction;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Batiment batiment = (Batiment) o;
        return Objects.equals(IDBatiment, batiment.IDBatiment) &&
                Objects.equals(Adresse, batiment.Adresse) &&
                Objects.equals(codePostal, batiment.codePostal) &&
                Objects.equals(Ville, batiment.Ville) &&
                Objects.equals(DateConstruction, batiment.DateConstruction) &&
                Objects.equals(BatActifON, batiment.BatActifON);
    }

    @Override
    public int hashCode() {
        return Objects.hash(IDBatiment, Adresse, codePostal, Ville, DateConstruction, BatActifON);
    }
}
