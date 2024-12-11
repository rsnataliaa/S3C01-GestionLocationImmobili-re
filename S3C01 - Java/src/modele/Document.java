package modele;

public class Document {

    private String IDDocument;
    private String NomDocument;
    private String TypeDocument;
    private String LienDocument;
    private String IDContrat;

    public Document(String IDDocument, String NomDocument, String TypeDocument, String LienDocument, Bail contrat) {
        this.IDDocument = IDDocument;
        this.NomDocument = NomDocument;
        this.TypeDocument = TypeDocument;
        this.LienDocument = LienDocument;
        this.IDContrat = contrat.toString();
    }
}
