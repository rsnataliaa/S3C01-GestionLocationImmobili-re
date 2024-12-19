package modele;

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
        return Adresse;
    }

    public String getCodePostal() {
        return CP;
    }

    public String getVille() {
        return Ville;
    }

    public String getDateConstruction() {
        return DateConstruction;
    }
}
