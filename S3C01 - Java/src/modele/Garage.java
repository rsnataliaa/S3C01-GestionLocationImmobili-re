package modele;

public class Garage extends Bien {

    private String Acces;

    public Garage(String IDBien, String NumFiscal, float Surface, String StatutBien, Batiment batiment,
                  String bienAssocie, String acces) {
        super(IDBien, NumFiscal, Surface, StatutBien, batiment, bienAssocie);
        this.Acces = acces;
    }
}
