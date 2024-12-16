package modele;

public class Logement extends Bien{

    private int NbPiece;
    private Map<String, List<String>> Equipements;
    private String Etage;

    public Logement(String ID, String NumFiscal, double Surface, String Statut, Batiment Bat, String IDBienAssocié, int nbPiece, String etage) {
        super(ID, NumFiscal, Surface, Statut, Bat, IDBienAssocié);
        this.NbPiece = nbPiece;
        this.Equipements = new HashMap<String, List<String>>(){};
    }

    public void setEquipement(String pièce, String equipement) {
        for (String key : this.Equipements.keySet()) {
            if (key = pièce) {
                this.Equipements.put(pièce,this.Equipements.get(pièce).add(equipement));
                return;
            }
        }
        List<String> list = new ArrayList<String>();
        list.add(equipement);
        this.Equipements.put(pièce, list);
    }
}
