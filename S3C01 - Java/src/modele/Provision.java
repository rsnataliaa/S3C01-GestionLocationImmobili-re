package modele;

public class Provision {

    private String IDProvision;
    private float ValeurProvision;
    private String DebutProvision;
    private String FinProvision;
    private Bail Bail;

    public Provision(String IDProvision, float ValeurProvision, String debutProvision, String FinProvision, Bail bail) {
        this.IDProvision = IDProvision;
        this.ValeurProvision = ValeurProvision;
        this.DebutProvision = DebutProvision;
        this.FinProvision = FinProvision;
        this.Bail = bail;
    }

    public String getIDProvision() {
        return this.IDProvision;
    }

    public void setIDProvision(final String IDProvision) {
        this.IDProvision = IDProvision;
    }

    public float getValeurProvision() {
        return this.ValeurProvision;
    }

    public void setValeurProvision(final float valeurProvision) {
        this.ValeurProvision = valeurProvision;
    }

    public String getDebutProvision() {
        return this.DebutProvision;
    }

    public void setDebutProvision(final String debutProvision) {
        this.DebutProvision = debutProvision;
    }

    public String getFinProvision() {
        return this.FinProvision;
    }

    public void setFinProvision(final String finProvision) {
        this.FinProvision = finProvision;
    }

    public Bail getBail() {
        return this.Bail;
    }

    public void setBail(final Bail bail) {
        this.Bail = bail;
    }
}
