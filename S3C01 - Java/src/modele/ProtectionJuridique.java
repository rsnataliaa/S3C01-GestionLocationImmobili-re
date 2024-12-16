package modele;

public class ProtectionJuridique {

    private String IDProtectionJuridique;
    private float ValeurProtectionJuridique;
    private int nbProtectionJuridique;
    private String DatePJ;
    private Float augmentationProtectionJuridique;
    private ProtectionJuridique IDProtectionJuridiquePrecedente;

    public ProtectionJuridique(String ID, float valeur, int nb, String Date, ProtectionJuridique IDPJPrec) {
        this.IDProtectionJuridique = ID;
        this.ValeurProtectionJuridique = valeur;
        this.nbProtectionJuridique = nb;
        this.DatePJ = Date;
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
