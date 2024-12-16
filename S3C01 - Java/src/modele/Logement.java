package modele;

import java.util.*;

public class Logement extends Bien {

    private int NbPiece;
    private Map<String, List<String>> Equipements;
    private String Etage;

    public Logement(String ID, String NumFiscal, float Surface, String Statut, Batiment Bat, String IDBienAssocié, int nbPiece, String etage) {
        super(ID, NumFiscal, Surface, Statut, Bat, IDBienAssocié);
        this.NbPiece = nbPiece;
        this.Equipements = new HashMap<String, List<String>>();
    }

    public void setEquipement(String piece, String equipement) {
        if (this.Equipements.containsKey(piece)) {
            List<String> listEquipementDeLaMap = this.Equipements.get(piece);
            listEquipementDeLaMap.add(equipement);
            this.Equipements.put(piece, listEquipementDeLaMap);
        } else {
            List<String> list = new ArrayList<String>();
            list.add(equipement);
            this.Equipements.put(piece, list);
        }
    }
}
