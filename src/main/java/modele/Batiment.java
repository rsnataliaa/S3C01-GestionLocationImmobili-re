package modele;

import java.util.Objects;

public class Batiment {

    private String IDBatiement;
    private String Adresse;
    private String CP;
    private String Ville;
    private String DateConstruction;


    public Batiment(String ID, String Adresse, String CodePostal, String Ville, String Date) {
        this.IDBatiement = ID;
        this.Adresse = Adresse;
        this.CP = CodePostal;
        this.Ville = Ville;
        this.DateConstruction = Date;
    }

    public String getIDBatiment() {
        return this.IDBatiement;
    }

    public String getAdresse() {
        return this.Adresse;
    }

    public String getCodePostal() {
        return this.CP;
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
        return Objects.equals(IDBatiement, batiment.IDBatiement) &&
                Objects.equals(Adresse, batiment.Adresse) &&
                Objects.equals(CP, batiment.CP) &&
                Objects.equals(Ville, batiment.Ville) &&
                Objects.equals(DateConstruction, batiment.DateConstruction);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.IDBatiement, this.Adresse, this.CP, this.Ville, this.DateConstruction);
    }
}
