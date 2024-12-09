package modele;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Assurance {

    private String numContrat;
    private float Prime;
    private float quotiteJurisprudence;
    private float montantQuotité;
    private float total;
    private float augmentationTotale;
    private String dateContrat;

    private String IDProtectionJuridique;
    private String IDBatiment;
    private String IDAssurancePrec;


    public Assurance(String nContrat, float prime, ProtectionJuridique PJ, float quotiteJurisprudence,
                     String Date, Batiment BatimentAssocie, String nContratPrec) {
        this.numContrat = nContrat;
        this.Prime = prime;
        this.quotiteJurisprudence = quotiteJurisprudence;
        this.montantQuotité = PJ.getValeurPJ() * quotiteJurisprudence;
        this.total = prime + PJ.getValeurPJ() * quotiteJurisprudence;
        // this.augmentationTotale = ...
        this.dateContrat = Date;

        this.IDAssurancePrec = nContratPrec;
        this.IDBatiment = BatimentAssocie.getIDBatiment();
        this.IDProtectionJuridique = PJ.getIDProtectionJuridique();
    }
}