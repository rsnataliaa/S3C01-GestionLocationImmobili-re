package modele;

public class Colocation extends Bail {

    private int nbMaxColocataires;
    private int nbColocatairesActuel;


    public Colocation(String ID, float Loyer, float Caution, int IndiceInit, String DateSignBail, float ValeurProvInit,
                      boolean Statut, Bien bien, int nbColocActuel, int nbMaxColoc) {
        super(ID, Loyer, Caution, IndiceInit, DateSignBail, ValeurProvInit, Statut, bien);
        this.nbMaxColocataires = nbMaxColoc;
        this.nbColocatairesActuel = nbColocActuel;
    }

    public Colocation(Bail bail, int nbColocActuel, int nbMaxColoc) {
        super(bail.getIDContrat(), bail.getLoyerTTC(), bail.getCaution(), bail.getIndiceInitial(), bail.getDateSignatureBail(), bail.getValeurProvisionInitiale(), bail.getStatutBail(), bail.getBien());
        this.nbMaxColocataires = nbMaxColoc;
        this.nbColocatairesActuel = nbColocActuel;
    }

    public int getNbMaxColocataires() {
        return this.nbMaxColocataires;
    }

    public int getNbColocatairesActuel() {
        return this.nbColocatairesActuel;
    }
}
