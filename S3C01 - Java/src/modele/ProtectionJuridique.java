package modele;

public class ProtectionJuridique {

    private String IDProtectionJuridique;
    private float ValeurProtectionJuridique;
    private int nbProtectionJuridique;
    private Float augmentationProtectionJuridique;
    private ProtectionJuridique IDProtectionJuridiquePrecedente;

    public ProtectionJuridique(String ID, float valeur, int nb, ProtectionJuridique IDPJPrec) {
        this.IDProtectionJuridique = ID;
        this.ValeurProtectionJuridique = valeur;
        this.nbProtectionJuridique = nb;
        this.augmentationProtectionJuridique = null;
        this.IDProtectionJuridiquePrecedente = IDPJPrec;
    }

    public String getIDProtectionJuridique() {
        return this.IDProtectionJuridique;
    }

    public float getValeurPJ() {
        return this.ValeurProtectionJuridique;
    }

    public void setAugmentationProtectionJuridique(Float augmentationProtectionJuridique) {
        this.augmentationProtectionJuridique = augmentationProtectionJuridique;
    }

}
