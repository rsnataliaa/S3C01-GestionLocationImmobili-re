package modele;

import modele.dao.DaoCompteurEauBatiment;
import modele.dao.requetes.RequeteSelectCompteurEauBatimentById;

import java.sql.SQLException;

public class CompteurEauBatiment {

    private String NumCompteur;
    private int IndiceCompteur;
    private String FactureEau;
    private float PartieFixe;
    private Float PartieVariable;
    private String DateChargeEau;
    private String IDCompteurEauPrec;

    public CompteurEauBatiment(String Num, int indice, String Facture, float fixe, String Date, String IDcompteurEauPrec) {
        this.NumCompteur = Num;
        this.IndiceCompteur = indice;
        this.FactureEau = Facture;
        this.PartieFixe = fixe;
        this.PartieVariable = null;
        this.DateChargeEau = Date;
        this.IDCompteurEauPrec = IDcompteurEauPrec;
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

}
