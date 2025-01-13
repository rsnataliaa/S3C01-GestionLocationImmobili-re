package modele;

public class Provision {

    private String IDProvision;
    private float ValeurProvision;
    private String DebutProvision;
    private String FinProvision;
    private String Statut;
    private Bail Bail;

    public Provision(String IDProvision, float ValeurProvision, String DebutProvision, String FinProvision, String Statut, Bail bail) {
        this.IDProvision = IDProvision;
        this.ValeurProvision = ValeurProvision;
        this.DebutProvision = DebutProvision;
        this.FinProvision = FinProvision;
        this.Statut = Statut;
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

    public String getStatut() {
        return this.Statut;
    }

    @Override
    public String toString() {
        return "Provision{" +
                "IDProvision='" + IDProvision + '\'' +
                ", ValeurProvision=" + ValeurProvision +
                ", DebutProvision='" + DebutProvision + '\'' +
                ", FinProvision='" + FinProvision + '\'' +
                ", Statut='" + Statut + '\'' +
                ", Bail=" + Bail +
                '}';
    }
}
