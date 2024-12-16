package modele;

public class ProtectionJuridique {

    private String IDProtectionJuridique;
    private float ValeurProtectionJuridique;
    private int nbProtectionJuridique;
    private float augmentationProtectionJuridique;
    private String IDProtectionJuridiquePrecedente;

    public ProtectionJuridique(String ID, float valeur, int nb, float augmentation, String IDPJPrec) {
        this.IDProtectionJuridique = ID;
        this.ValeurProtectionJuridique = valeur;
        this.nbProtectionJuridique = nb;
        this.augmentationProtectionJuridique = augmentation;
        this.IDProtectionJuridiquePrecedente = IDPJPrec;
    }

    public String getIDProtectionJuridique() {
        return this.IDProtectionJuridique;
    }

    public float getValeurPJ() {
        return this.ValeurProtectionJuridique;
    }

}
