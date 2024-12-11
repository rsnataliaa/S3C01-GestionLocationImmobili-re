package modele;

import java.util.HashMap;
import java.util.Map;

public class Logement extends Bien {

    private int NbPiece;
    private Map<String, String> Equipements;
    private String Etage;

    public Logement(String ID, String NumFiscal, float Surface, String Statut, Batiment Bat, String IDBienAssocie,
                    int nbPiece, String etage) {
        super(ID, NumFiscal, Surface, Statut, Bat, IDBienAssocie);
        this.NbPiece = nbPiece;
        this.Equipements = new HashMap<>();
        this.Etage = etage;
    }
}
