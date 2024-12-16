package modele;

public class Garage extends Bien {

    private String Acces;

    public Garage(String IDBien, String NumFiscal, float Surface, String StatutBien, String compAddr,
                  Batiment batiment, Bien bienAssocie, String acces) {
        super(IDBien, NumFiscal, Surface, StatutBien, compAddr, batiment, bienAssocie);
        this.Acces = acces;
    }
}
