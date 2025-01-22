package modele;

import modele.dao.DaoCompteurEauBatiment;
import modele.dao.requetes.RequeteSelectCompteurEauBatimentById;

import java.sql.SQLException;

public class CompteurEauBatiment {

    private String NumCompteur;
    private int IndiceCompteur;
    private Float MontantFactureEau;
    private Float PartieFixe;
    private Float PartieVariable;
    private String DateChargeEau;
    private String numCompteurEauPrec;
    private Boolean CEBBatActifON;
    private ChargeBatiment chargeBatiment;

    public CompteurEauBatiment(String NumCompteur, int IndiceCompteur, Float MontantFactureEau , Float PartieFixe,
                               String DateChargeEau, String numCompteurEauPrec, ChargeBatiment chargeBatiment) {
        this.NumCompteur = NumCompteur;
        this.IndiceCompteur = IndiceCompteur;
        this.MontantFactureEau = MontantFactureEau;
        this.PartieFixe = PartieFixe;
        this.PartieVariable = null;
        this.DateChargeEau = DateChargeEau;
        this.numCompteurEauPrec = numCompteurEauPrec;
        this.CEBBatActifON = false;
        this.chargeBatiment = chargeBatiment;
    }

    public void setPartieVariable(Float PartieVariable) {
        this.PartieVariable = PartieVariable;
    }

    public String getnumCompteurEauPrec() {
        return this.numCompteurEauPrec;
    }

    public CompteurEauBatiment getCompteurEauPrec() {
        try {
            return new DaoCompteurEauBatiment().findById(new RequeteSelectCompteurEauBatimentById(), this.numCompteurEauPrec);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public String getNumCompteur() {
        return this.NumCompteur;
    }

    public void setNumCompteur(String numCompteur) {
        this.NumCompteur = numCompteur;
    }

    public int getIndiceCompteur() {
        return this.IndiceCompteur;
    }

    public void setIndiceCompteur(int indiceCompteur) {
        this.IndiceCompteur = indiceCompteur;
    }

    public Float getMontantFactureEau() {
        return this.MontantFactureEau;
    }

    public void setMontantFactureEau(Float MontantFactureEau) {
        this.MontantFactureEau = MontantFactureEau;
    }

    public Float getPartieFixe() {
        return this.PartieFixe;
    }

    public void setPartieFixe(Float partieFixe) {
        this.PartieFixe = partieFixe;
    }

    public Float getPartieVariable() {
        return this.PartieVariable;
    }

    public String getDateChargeEau() {
        return this.DateChargeEau;
    }

    public void setDateChargeEau(String dateChargeEau) {
        this.DateChargeEau = dateChargeEau;
    }

    public void setnumCompteurEauPrec(String numCompteurEauPrec) {
        this.numCompteurEauPrec = numCompteurEauPrec;
    }

    public ChargeBatiment getChargeBatiment() {
        return this.chargeBatiment;
    }

    public void setChargeBatiment(ChargeBatiment chargeBatiment) {
        this.chargeBatiment = chargeBatiment;
    }

    public Boolean getCEBBatActifON() {
        return this.CEBBatActifON;
    }

    public void setCEBBatActifON(Boolean CEBBatActifON) {
        this.CEBBatActifON = CEBBatActifON;
    }

    @Override
    public String toString() {
        return "CompteurEauBatiment{" +
                "NumCompteur='" + NumCompteur + '\'' +
                ", IndiceCompteur=" + IndiceCompteur +
                ", MontantFactureEau=" + MontantFactureEau +
                ", PartieFixe=" + PartieFixe +
                ", PartieVariable=" + PartieVariable +
                ", DateChargeEau='" + DateChargeEau + '\'' +
                ", numCompteurEauPrec='" + numCompteurEauPrec + '\'' +
                ", chargeBatiment=" + chargeBatiment +
                '}';
    }
}
