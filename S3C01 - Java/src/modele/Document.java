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

    public String getIDDocument() {
        return this.IDDocument;
    }

    public void setIDDocument(final String IDDocument) {
        this.IDDocument = IDDocument;
    }

    public String getNomDocument() {
        return this.NomDocument;
    }

    public void setNomDocument(final String nomDocument) {
        this.NomDocument = nomDocument;
    }

    public String getTypeDocument() {
        return this.TypeDocument;
    }

    public void setTypeDocument(final String typeDocument) {
        this.TypeDocument = typeDocument;
    }

    public String getLienDocument() {
        return this.LienDocument;
    }

    public void setLienDocument(final String lienDocument) {
        this.LienDocument = lienDocument;
    }

    public Bail getBail() {
        return this.Bail;
    }

    public String getIDBail() {
        return this.Bail.getIDContrat();
    }

    public void setBail(final Bail bail) {
        this.Bail = bail;
    }
}
