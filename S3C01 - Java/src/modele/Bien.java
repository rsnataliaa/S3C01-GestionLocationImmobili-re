package modele;

public class Bien {

    private String IDBien;
    private String NumeroFiscal;
    private float Surface;
    private String StatutBien;
    private String ComplementAdresse;

    private Batiment Batiment;
    private Bien BienAssocie;


    public Bien(String ID, String NumFiscal, float Surface, String Statut, String compAddr, Batiment Bat, Bien IDBienAssocie) {
        this.IDBien = ID;
        this.NumeroFiscal = NumFiscal;
        this.Surface = Surface;
        this.StatutBien = Statut;
        this.ComplementAdresse = compAddr;
        this.Batiment = Bat;
        this.BienAssocie = IDBienAssocie;
    }

    public String getIDBien() {
        return this.IDBien;
    }

    public String getNumeroFiscal() {
        return this.NumeroFiscal;
    }

    public float getSurface() {
        return this.Surface;
    }

    public String getStatutBien() {
        return this.StatutBien;
    }

    public String getComplementAdresse() {
        return this.ComplementAdresse;
    }

    public Batiment getBatiment() {
        return this.Batiment;
    }

    public Bien getBienAssocie() {
        return this.BienAssocie;
    }
}
