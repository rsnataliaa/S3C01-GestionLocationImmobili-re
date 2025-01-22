package modele;
import modele.dao.DaoBien;
import modele.dao.requetes.RequeteSelectBienById;

import java.sql.SQLException;
import java.util.Objects;

public class Bien {

    private String IDBien;
    private String NumeroFiscal;
    private Float Surface;
    private String StatutBien;
    private String ComplementAdresse;

    private Batiment Batiment;
    private String IDBienAssocie;


    public Bien(String ID, String NumFiscal, Float Surface, String Statut, String compAddr, Batiment Bat, String IDBienAssocie) {
        this.IDBien = ID;
        this.NumeroFiscal = NumFiscal;
        this.Surface = Surface;
        this.StatutBien = Statut;
        this.ComplementAdresse = compAddr;
        this.Batiment = Bat;
        this.IDBienAssocie = IDBienAssocie;
    }

    public String getIDBien() {
        return this.IDBien;
    }

    public String getNumeroFiscal() {
        return this.NumeroFiscal;
    }

    public Float getSurface() {
        return this.Surface;
    }

    public String getStatutBien() {
        return this.StatutBien;
    }

    public String getComplementAdresse() {
        return this.ComplementAdresse;
    }

    public Batiment getBatiment() {
        return this.Batiment;
    }

    public String getIDBienAssocie() {
        return this.IDBienAssocie;
    }

    public Bien getBienAssoscie() {
        try {
            return new DaoBien().findById(new RequeteSelectBienById(), this.IDBienAssocie);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void setIDBien(String IDBien) {
        this.IDBien = IDBien;
    }

    public void setNumeroFiscal(String numeroFiscal) {
        this.NumeroFiscal = numeroFiscal;
    }

    public void setSurface(Float surface) {
        this.Surface = surface;
    }

    public void setStatutBien(String statutBien) {
        this.StatutBien = statutBien;
    }

    public void setComplementAdresse(String complementAdresse) {
        this.ComplementAdresse = complementAdresse;
    }

    public void setBatiment(modele.Batiment batiment) {
        this.Batiment = batiment;
    }

    public void setIDBienAssocie(String IDBienAssocie) {
        this.IDBienAssocie = IDBienAssocie;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Bien bien)) return false;
        return Float.compare(Surface, bien.Surface) == 0 &&
                Objects.equals(IDBien, bien.IDBien) &&
                Objects.equals(NumeroFiscal, bien.NumeroFiscal) &&
                Objects.equals(StatutBien, bien.StatutBien) &&
                Objects.equals(ComplementAdresse, bien.ComplementAdresse) &&
                this.getBatiment().equals(bien.getBatiment()) &&
                Objects.equals(IDBienAssocie, bien.IDBienAssocie);
    }

    @Override
    public int hashCode() {
        return Objects.hash(IDBien, NumeroFiscal, Surface, StatutBien, ComplementAdresse, Batiment, IDBienAssocie);
    }
}
