package modele;

public class Bien {

    private String IDBien;
    private String NumeroFiscal;
    private float Surface;
    private String StatutBien;

    private String IDBatiment;
    private String IDBienAssocie;


    public Bien(String ID, String NumFiscal, float Surface, String Statut, Batiment Bat, String IDBienAssocie) {
        this.IDBien = ID;
        this.NumeroFiscal = NumFiscal;
        this.Surface = Surface;
        this.StatutBien = Statut;
        this.IDBatiment = Bat.getIDBatiment();
        this.IDBienAssocie = IDBienAssocie;
    }

    public String getIDBien() {
        return this.IDBien;
    }
}
