package modele;

public class Colocation extends Bail {

    private int NbMaxColocataires;
    private int NbColocatairesActuel;


    public Colocation(String ID, float Loyer, float Caution, int IndiceInit, String DateSignBail,
                      float ValeurProvInit, String Statut, Bien bien, int nbMaxColoc, int nbColocActu) {
        super(ID, Loyer, Caution, IndiceInit, DateSignBail, ValeurProvInit, Statut, bien);
        this.NbMaxColocataires = nbMaxColoc;
        this.NbColocatairesActuel = nbColocActu;
    }
}
