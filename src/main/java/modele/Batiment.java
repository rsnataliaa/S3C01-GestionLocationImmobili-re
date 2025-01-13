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
    public boolean equals(final Object o) {
        if (!(o instanceof Batiment batiment)) return false;
        return Objects.equals(this.IDBatiement, batiment.IDBatiement) && Objects.equals(this.Adresse, batiment.Adresse) && Objects.equals(this.CP, batiment.CP) && Objects.equals(this.Ville, batiment.Ville) && Objects.equals(this.DateConstruction, batiment.DateConstruction);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.IDBatiement, this.Adresse, this.CP, this.Ville, this.DateConstruction);
    }
}
