package controller.bien;

public class LogementTableViewData {
    private String id;
    private String numeroFiscal;
    private float surface;
    private String statut;
    private String adresse;
    private String ville;
    private String codePostal;
    private String complementAdresse;
    private String idBienAssocie;
    private Integer nbPiece; // Pour les logements
    private String acces;    // Pour les garages

    public LogementTableViewData(String id, String numeroFiscal, float surface, String statut, String adresse,
                                 String ville, String codePostal, String complementAdresse,
                                 String idBienAssocie, Integer nbPiece, String acces) {
        this.id = id;
        this.numeroFiscal = numeroFiscal;
        this.surface = surface;
        this.statut = statut;
        this.adresse = adresse;
        this.ville = ville;
        this.codePostal = codePostal;
        this.complementAdresse = complementAdresse;
        this.idBienAssocie = idBienAssocie;
        this.nbPiece = nbPiece;
        this.acces = acces;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNumeroFiscal() {
        return numeroFiscal;
    }

    public void setNumeroFiscal(String numeroFiscal) {
        this.numeroFiscal = numeroFiscal;
    }

    public float getSurface() {
        return surface;
    }

    public void setSurface(float surface) {
        this.surface = surface;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public String getCodePostal() {
        return codePostal;
    }

    public void setCodePostal(String codePostal) {
        this.codePostal = codePostal;
    }

    public String getComplementAdresse() {
        return complementAdresse;
    }

    public void setComplementAdresse(String complementAdresse) {
        this.complementAdresse = complementAdresse;
    }

    public String getIdBienAssocie() {
        return idBienAssocie;
    }

    public void setIdBienAssocie(String idBienAssocie) {
        this.idBienAssocie = idBienAssocie;
    }

    public Integer getNbPiece() {
        return nbPiece;
    }

    public void setNbPiece(Integer nbPiece) {
        this.nbPiece = nbPiece;
    }

    public String getAcces() {
        return acces;
    }

    public void setAcces(String acces) {
        this.acces = acces;
    }
}
