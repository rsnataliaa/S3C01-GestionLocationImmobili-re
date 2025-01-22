package modele;

import java.io.File;

public class Document {

    private String iDDocument;
    private String nomDocument;
    private String typeDocument;
    private String dateAjout;
    private File fichier;
    private Boolean ArchiverON;
    private Bail bail;

    public Document(String IDDocument, String NomDocument, String TypeDocument, String LienDocument,
                    String  dateAjout, Bail contrat) {
        this.iDDocument = IDDocument;
        this.nomDocument = NomDocument;
        this.typeDocument = TypeDocument;
        this.fichier = new File(LienDocument);
        this.dateAjout = dateAjout;
        this.ArchiverON = false;
        this.bail = contrat;
    }

    public Boolean getArchiverON() {
        return this.ArchiverON;
    }

    public void setArchiverON(Boolean archiverON) {
        this.ArchiverON = archiverON;
    }

    public String getDateAjout() {
        return this.dateAjout;
    }

    public void setDateAjout(final String dateAjout) {
        this.dateAjout = dateAjout;
    }

    public String getIDDocument() {
        return this.iDDocument;
    }

    public void setIDDocument(String IDDocument) {
        this.iDDocument = IDDocument;
    }

    public String getNomDocument() {
        return this.nomDocument;
    }

    public void setNomDocument(String nomDocument) {
        this.nomDocument = nomDocument;
    }

    public String getTypeDocument() {
        return this.typeDocument;
    }

    public void setTypeDocument( String typeDocument) {
        this.typeDocument = typeDocument;
    }

    public File getFichier() {
        return this.fichier;
    }

    public void setFichier(File fichier) {
        this.fichier = fichier;
    }

    public Bail getBail() {
        return this.bail;
    }

    public void setBail(Bail bail) {
        this.bail = bail;
    }
}
