package modele;

import java.util.Objects;

public class Provision {

    private String IDProvision;
    private float ValeurProvision;
    private String DebutProvision;
    private String FinProvision;
    private Boolean ProvisionActifON;
    private Bail Bail;

    public Provision(String IDProvision, float ValeurProvision, String DebutProvision, String FinProvision, Bail bail) {
        this.IDProvision = IDProvision;
        this.ValeurProvision = ValeurProvision;
        this.DebutProvision = DebutProvision;
        this.FinProvision = FinProvision;
        this.ProvisionActifON = false;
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

    public Boolean getProvisionActifON() {
        return this.ProvisionActifON;
    }

    public void setProvisionActifON(Boolean provisionActifON) {
        this.ProvisionActifON = provisionActifON;
    }

    @Override
    public String toString() {
        return "Provision{" +
                "IDProvision='" + IDProvision + '\'' +
                ", ValeurProvision=" + ValeurProvision +
                ", DebutProvision='" + DebutProvision + '\'' +
                ", FinProvision='" + FinProvision + '\'' +
                ", Statut='" + ProvisionActifON + '\'' +
                ", Bail=" + Bail +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Provision provision = (Provision) o;
        return Float.compare(ValeurProvision, provision.ValeurProvision) == 0 &&
                Objects.equals(IDProvision, provision.IDProvision) &&
                Objects.equals(DebutProvision, provision.DebutProvision) &&
                Objects.equals(FinProvision, provision.FinProvision) &&
                Objects.equals(ProvisionActifON, provision.ProvisionActifON) &&
                Objects.equals(provision.getBail().getIDContrat(), Bail.getIDContrat());
    }

    @Override
    public int hashCode() {
        return Objects.hash(IDProvision, ValeurProvision, DebutProvision, FinProvision, ProvisionActifON, Bail);
    }
}
