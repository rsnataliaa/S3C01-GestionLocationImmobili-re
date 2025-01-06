package modele;

import modele.dao.DaoProtectionJuridique;
import modele.dao.requetes.RequeteSelectProtectionJuridiqueById;

import java.sql.SQLException;

public class ProtectionJuridique {

    private String IDProtectionJuridique;
    private float ValeurProtectionJuridique;
    private int nbProtectionJuridique;
    private String DatePJ;
    private Float augmentationProtectionJuridique;
    private String IDProtectionJuridiquePrecedente;

    private static final DaoProtectionJuridique daoProtectionJuridique = new DaoProtectionJuridique();

    public ProtectionJuridique(String ID, float valeur, int nb, String Date, String IDPJPrec) {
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

    public int getNbProtectionJuridique() {
        return this.nbProtectionJuridique;
    }

    public String getDatePJ() {
        return this.DatePJ;
    }

    public Float getAugmentationProtectionJuridique() {
        return this.augmentationProtectionJuridique;
    }

    public String getIDProtectionJuridiquePrecedente() {
        return this.IDProtectionJuridiquePrecedente;
    }

    public ProtectionJuridique getProtectionJuridiquePrec() {
        ProtectionJuridique protectionJuridiquePrec = null;
        try {
            protectionJuridiquePrec = daoProtectionJuridique.findById(new RequeteSelectProtectionJuridiqueById(), this.getIDProtectionJuridiquePrecedente());
            return protectionJuridiquePrec;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return protectionJuridiquePrec;
    }

    public void setAugmentationProtectionJuridique(Float augmentationProtectionJuridique) {
        this.augmentationProtectionJuridique = augmentationProtectionJuridique;
    }

}
