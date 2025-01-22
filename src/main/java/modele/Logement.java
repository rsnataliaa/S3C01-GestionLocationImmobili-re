package modele;

import java.util.*;

public class Logement extends Bien {

    private int NbPiece;
    private Map<String, List<String>> Equipements;

    public Logement(String ID, String NumFiscal, float Surface, String Statut, String compAddr, Batiment Bat,
                    String IDBienAssocie, int nbPiece) {
        super(ID, NumFiscal, Surface, Statut, compAddr, Bat, IDBienAssocie);
        this.NbPiece = nbPiece;
        this.Equipements = new HashMap<String, List<String>>();
    }
    public Logement(Bien bien, int nbPiece) {
        super(bien.getIDBien(), bien.getNumeroFiscal(), bien.getSurface(), bien.getStatutBien(),
                bien.getComplementAdresse(),bien.getBatiment(), bien.getIDBienAssocie());
        this.NbPiece = nbPiece;
        this.Equipements = new HashMap<String, List<String>>();
    }
    public Logement(int nbPiece) {
        super(null,null,null,null,null,null,null );
        this.NbPiece = nbPiece;
        this.Equipements = new HashMap<String, List<String>>();
    }

    public Bien getBien() {
        return new Bien(super.getIDBien(),super.getNumeroFiscal(), super.getSurface(), super.getStatutBien(),
                super.getComplementAdresse(), super.getBatiment(), super.getIDBienAssocie());
    }
    public void setEquipements(Map<String, List<String>> equipements) {
        this.Equipements = equipements;
    }

    public Map<String, List<String>> getEquipements() {
        return this.Equipements;
    }

    public void setBien(Bien bien) {
        super.setIDBien(bien.getIDBien());
        super.setNumeroFiscal(bien.getNumeroFiscal());
        super.setSurface(bien.getSurface());
        super.setStatutBien(bien.getStatutBien());
        super.setComplementAdresse(bien.getComplementAdresse());
        super.setBatiment(bien.getBatiment());
        super.setIDBienAssocie(bien.getIDBienAssocie());
    }
    public int getNbPiece() {
        return this.NbPiece;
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
                throw new IllegalArgumentException("Ajoutez des pièces");
            }
        }
    }

    public String getStringEquipements() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, List<String>> entry : this.Equipements.entrySet()) {
            sb.append(entry.getKey()).append("=");
            sb.append(String.join(",", entry.getValue()));
            sb.append(";");
        }
        return sb.toString();
    }

    public int getNbEquipements() {
        return this.Equipements.size();
    }
    public void setStringEquipements(String str) {
        if (str != null && !str.equals("")) {
            Map<String, List<String>> map = new HashMap<>();
            String[] entries = str.split(";");
            for (String entry : entries) {
                if (!entry.isEmpty()) {
                    String[] keyValue = entry.split("=", 2);
                    String key = keyValue[0];
                    List<String> values = new ArrayList<>();
                    if (keyValue.length > 1 && !keyValue[1].isEmpty()) {
                        values = Arrays.asList(keyValue[1].split(","));
                    }
                    map.put(key, values);
                }
            }
            this.Equipements = map;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Logement logement = (Logement) o;
        return NbPiece == logement.NbPiece &&
                Objects.equals(Equipements, logement.Equipements);
    }

    @Override
    public int hashCode() {
        return Objects.hash(NbPiece, Equipements);
    }

    @Override
    public String toString() {
        return "Logement{" +
                "Equipements=" + getStringEquipements() +
                ", NbPiece=" + NbPiece +
                '}';
    }
}
