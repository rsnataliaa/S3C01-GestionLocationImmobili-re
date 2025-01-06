package modele;

import java.util.*;

public class Logement extends Bien {

    private int NbPiece;
    private Map<String, List<String>> Equipements;

    public Logement(String ID, String NumFiscal, float Surface, String Statut, String compAddr, Batiment Bat, String IDBienAssocie, int nbPiece) {
        super(ID, NumFiscal, Surface, Statut, compAddr, Bat, IDBienAssocie);
        this.NbPiece = nbPiece;
        this.Equipements = new HashMap<String, List<String>>();
    }
    public Logement(Bien bien, int nbPiece) {
        super(bien.getIDBien(), bien.getNumeroFiscal(), bien.getSurface(), bien.getStatutBien(), bien.getComplementAdresse(),bien.getBatiment(), bien.getIDBienAssocie());
        this.NbPiece = nbPiece;
        this.Equipements = new HashMap<String, List<String>>();
    }

    public int getNbPiece() {
        return NbPiece;
    }

    public void setNbPiece(int nbPiece) {
        this.NbPiece = nbPiece;
    }

    public List<String> getEquipementsPiece(String piece, String equipement) {
        return this.Equipements.get(piece);
    }

    public void setEquipement(String piece, String equipement) {
        if (this.Equipements.containsKey(piece)) {
            List<String> listEquipementDeLaMap = this.Equipements.get(piece);
            listEquipementDeLaMap.add(equipement);
            this.Equipements.put(piece, listEquipementDeLaMap);
        } else {
            if (this.Equipements.size() < this.NbPiece) {
                List<String> list = new ArrayList<String>();
                list.add(equipement);
                this.Equipements.put(piece, list);
            }  else {
                throw new IllegalArgumentException("Trop de pieces");
            }
        }
    }
}
