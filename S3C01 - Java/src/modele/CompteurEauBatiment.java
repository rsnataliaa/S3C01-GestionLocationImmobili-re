package modele;

import modele.dao.DaoCompteurEauBatiment;
import modele.dao.requetes.RequeteSelectCompteurEauBatimentById;

import java.sql.SQLException;

public class CompteurEauBatiment {

    private String NumCompteur;
    private int IndiceCompteur;
    private float MontantFactureEau;
    private float PartieFixe;
    private Float PartieVariable;
    private String DateChargeEau;
    private String IDCompteurEauPrec;
    private ChargeBatiment chargeBatiment;

    public CompteurEauBatiment(String Num, int indice, float Facture, float fixe, String Date, String IDcompteurEauPrec, ChargeBatiment chargeBatiment) {
        this.NumCompteur = Num;
        this.IndiceCompteur = indice;
        this.MontantFactureEau = Facture;
        this.PartieFixe = fixe;
        this.PartieVariable = null;
        this.DateChargeEau = Date;
        this.IDCompteurEauPrec = IDcompteurEauPrec;
        this.chargeBatiment = chargeBatiment;
    }

    public void setPartieVariable(Float PartieVariable) {
        this.PartieVariable = PartieVariable;
    }

    public String getIDCompteurEauPrec() {
        return this.IDCompteurEauPrec;
    }

    public CompteurEauBatiment getCompteurEauPrec() {
        try {
            return new DaoCompteurEauBatiment().findById(new RequeteSelectCompteurEauBatimentById(), this.IDCompteurEauPrec);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public String getNumCompteur() {
        return NumCompteur;
    }

    public void setNumCompteur(String numCompteur) {
        NumCompteur = numCompteur;
    }

    public int getIndiceCompteur() {
        return IndiceCompteur;
    }

    public void setIndiceCompteur(int indiceCompteur) {
        IndiceCompteur = indiceCompteur;
    }

    public float getFactureEau() {
        return this.MontantFactureEau;
    }

    public void setFactureEau(float factureEau) {
        this.MontantFactureEau = factureEau;
    }

    public float getPartieFixe() {
        return PartieFixe;
    }

    public void setPartieFixe(float partieFixe) {
        PartieFixe = partieFixe;
    }

    public Float getPartieVariable() {
        return PartieVariable;
    }

    public String getDateChargeEau() {
        return DateChargeEau;
    }

    public void setDateChargeEau(String dateChargeEau) {
        DateChargeEau = dateChargeEau;
    }

    public void setIDCompteurEauPrec(String IDCompteurEauPrec) {
        this.IDCompteurEauPrec = IDCompteurEauPrec;
    }

    public ChargeBatiment getChargeBatiment() {
        return chargeBatiment;
    }

    public void setChargeBatiment(ChargeBatiment chargeBatiment) {
        this.chargeBatiment = chargeBatiment;
    }

}
