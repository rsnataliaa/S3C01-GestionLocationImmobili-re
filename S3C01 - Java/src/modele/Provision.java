package modele;

public class Provision {

    private String IDProvision;
    private float ValeurProvision;
    private String DateProvision;
    private String FinProvision;
    private Bail Bail;

    public Provision(String IDProvision, float ValeurProvision, String DateProvision, String FinProvision, Bail bail) {
        this.IDProvision = IDProvision;
        this.ValeurProvision = ValeurProvision;
        this.DateProvision = DateProvision;
        this.FinProvision = FinProvision;
        this.Bail = bail;
    }
}
