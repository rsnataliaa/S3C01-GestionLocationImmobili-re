package modele;

import modele.dao.DaoBatiment;

import java.sql.SQLException;
import java.util.Objects;

public class Batiment {

    private String IDBatiment;
    private String Adresse;
    private String codePostal;
    private String Ville;
    private String DateConstruction;


    public Batiment(String ID, String Adresse, String CodePostal, String Ville, String Date) {
        this.IDBatiment = ID;
        this.Adresse = Adresse;
        this.codePostal = CodePostal;
        this.Ville = Ville;
        this.DateConstruction = Date;
    }
    public Batiment(String Adresse, String CodePostal, String Ville, String Date) {
        this.IDBatiment = createIDBatiment();
        this.Adresse = Adresse;
        this.codePostal = CodePostal;
        this.Ville = Ville;
        this.DateConstruction = Date;
    }

    public String createIDBatiment() {
        try {
            int size = new DaoBatiment().findAll().size();
            return "BAT" + (size + 1);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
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
    public boolean equals(final Object o) {
        if (!(o instanceof Batiment batiment)) return false;
        return Objects.equals(this.IDBatiment, batiment.IDBatiment) && Objects.equals(this.Adresse, batiment.Adresse) && Objects.equals(this.codePostal, batiment.codePostal) && Objects.equals(this.Ville, batiment.Ville) && Objects.equals(this.DateConstruction, batiment.DateConstruction);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.IDBatiment, this.Adresse, this.codePostal, this.Ville, this.DateConstruction);
    }
}
