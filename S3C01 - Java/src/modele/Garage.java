package modele;

public class Garage extends Bien {

    private String Acces;

    /* Pas utile vu qu'il faut créer un bien avant

    public Garage(String IDBien, String NumFiscal, float Surface, String StatutBien, String compAddr,
                  Batiment batiment, String IDBienAssocie, String acces) {
        super(IDBien, NumFiscal, Surface, StatutBien, compAddr, batiment, IDBienAssocie);
        this.Acces = acces;
    }
    */

    public Garage(Bien bien, String acces) {
        super(bien.getIDBien(), bien.getNumeroFiscal(), bien.getSurface(), bien.getStatutBien(), bien.getComplementAdresse(),bien.getBatiment(), bien.getIDBienAssocie());
        this.Acces = acces;
    }

    public String getAcces() {
        return this.Acces;
    }

    public void setAcces(String acces) {
        this.Acces = acces;
    }

}
