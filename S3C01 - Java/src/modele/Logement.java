package modele;

public class Logement extends Bien {

    private int NbPiece;
    private String Equipements;
    private String Etage;

    public Logement(String ID, String NumFiscal, float Surface, String Statut, Batiment Bat, String IDBienAssocie,
                    int nbPiece, String equipements, String etage) {
        super(ID, NumFiscal, Surface, Statut, Bat, IDBienAssocie);
        this.NbPiece = nbPiece;
        this.Equipements = equipements;
        this.Etage = etage;
    }
}
