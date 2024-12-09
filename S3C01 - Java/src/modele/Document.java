package modele;

public class Document {

    private String IDDocument;
    private String NomDocument;
    private String TypeDocument;
    private String LienDocument;

    public Document(String IDDocument, String NomDocument, String TypeDocument, String LienDocument) {
        this.IDDocument = IDDocument;
        this.NomDocument = NomDocument;
        this.TypeDocument = TypeDocument;
        this.LienDocument = LienDocument;
    }
}
