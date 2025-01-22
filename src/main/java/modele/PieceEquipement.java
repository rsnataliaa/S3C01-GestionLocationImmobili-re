package modele;

public class PieceEquipement {

    private final String piece;
    private final String equipement;

    public PieceEquipement(String piece, String equipement) {
        this.piece = piece;
        this.equipement = equipement;
    }

    public String getPiece() {
        return this.piece;
    }

    public String getEquipement() {
        return this.equipement;
    }
}
