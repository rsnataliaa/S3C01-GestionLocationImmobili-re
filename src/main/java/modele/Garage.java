package modele;

public class Garage extends Bien {

    private String Acces;

    public Garage(Bien bien, String acces) {
        super(bien.getIDBien(), bien.getNumeroFiscal(), bien.getSurface(), bien.getStatutBien(),
                bien.getComplementAdresse(), bien.getBatiment(), bien.getIDBienAssocie());
        this.Acces = acces;
    }

    public String getAcces() {
        return Acces;
    }

    public void setAcces(String acces) {
        if (acces.equals("")) {
            throw new IllegalArgumentException("Acces invalide");
        }
        Acces = acces;
    }

    @Override
    public String toString() {
        return "Garage{" +
                "Acces='" + Acces + '\'' +
                '}';
    }

    public Bien getBien() {
        return new Bien(super.getIDBien(), super.getNumeroFiscal(), super.getSurface(), super.getStatutBien(),
                super.getComplementAdresse(), super.getBatiment(), super.getIDBienAssocie());
    }
}
