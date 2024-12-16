package modele;

public class Document {

    private String IDDocument;
    private String NomDocument;
    private String TypeDocument;
    private String LienDocument;
    private Bail Bail;

    public Document(String IDDocument, String NomDocument, String TypeDocument, String LienDocument, Bail contrat) {
        this.IDDocument = IDDocument;
        this.NomDocument = NomDocument;
        this.TypeDocument = TypeDocument;
        this.LienDocument = LienDocument;
        this.Bail = contrat;
    }
}
