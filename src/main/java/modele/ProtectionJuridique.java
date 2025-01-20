package modele;

import modele.dao.DaoProtectionJuridique;
import modele.dao.requetes.RequeteSelectProtectionJuridiqueById;

import java.sql.SQLException;
import java.util.Objects;

public class ProtectionJuridique {

    private String IDProtectionJuridique;
    private Float ValeurProtectionJuridique;
    private Integer nbProtectionJuridique;
    private String DatePJ;
    private Float augmentationProtectionJuridique;
    private Boolean PJActifON;
    private String IDProtectionJuridiquePrecedente;


    private static final DaoProtectionJuridique daoProtectionJuridique = new DaoProtectionJuridique();

    public ProtectionJuridique(String ID, Float valeur, Integer nb, String Date, String IDPJPrec) {
        this.IDProtectionJuridique = ID;
        this.ValeurProtectionJuridique = valeur;
        this.nbProtectionJuridique = nb;
        this.DatePJ = Date;
        this.augmentationProtectionJuridique = null;
        this.PJActifON = false;
        this.IDProtectionJuridiquePrecedente = IDPJPrec;
    }

    public Boolean getPJActifON() {
        return PJActifON;
    }

    public void setPJActifON(Boolean PJActifON) {
        this.PJActifON = PJActifON;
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

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ProtectionJuridique that = (ProtectionJuridique) o;
        return Objects.equals(IDProtectionJuridique, that.IDProtectionJuridique) && Objects.equals(ValeurProtectionJuridique, that.ValeurProtectionJuridique) && Objects.equals(nbProtectionJuridique, that.nbProtectionJuridique) && Objects.equals(DatePJ, that.DatePJ)  && Objects.equals(PJActifON, that.PJActifON) && Objects.equals(IDProtectionJuridiquePrecedente, that.IDProtectionJuridiquePrecedente);
    }

    @Override
    public int hashCode() {
        return Objects.hash(IDProtectionJuridique, ValeurProtectionJuridique, nbProtectionJuridique, DatePJ, augmentationProtectionJuridique, PJActifON, IDProtectionJuridiquePrecedente);
    }

    @Override
    public String toString() {
        return "ProtectionJuridique{" +
                "IDProtectionJuridique='" + IDProtectionJuridique + '\'' +
                ", ValeurProtectionJuridique=" + ValeurProtectionJuridique +
                ", nbProtectionJuridique=" + nbProtectionJuridique +
                ", DatePJ='" + DatePJ + '\'' +
                ", augmentationProtectionJuridique=" + augmentationProtectionJuridique +
                ", PJActifON=" + PJActifON +
                ", IDProtectionJuridiquePrecedente='" + IDProtectionJuridiquePrecedente + '\'' +
                '}';
    }

    public void setIDProtectionJuridique(String IDProtectionJuridique) {
        this.IDProtectionJuridique = IDProtectionJuridique;
    }

    public Float getValeurProtectionJuridique() {
        return ValeurProtectionJuridique;
    }

    public void setValeurProtectionJuridique(Float valeurProtectionJuridique) {
        ValeurProtectionJuridique = valeurProtectionJuridique;
    }

    public void setNbProtectionJuridique(Integer nbProtectionJuridique) {
        this.nbProtectionJuridique = nbProtectionJuridique;
    }

    public void setDatePJ(String datePJ) {
        DatePJ = datePJ;
    }

    public void setIDProtectionJuridiquePrecedente(String IDProtectionJuridiquePrecedente) {
        this.IDProtectionJuridiquePrecedente = IDProtectionJuridiquePrecedente;
    }
}
