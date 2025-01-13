package controller;

import javafx.event.ActionEvent;
import javafx.scene.input.MouseEvent;
import utils.SceneManager;

public class AccueilController {

    public void openAccueil(MouseEvent event) {
        SceneManager.switchScene("Accueil.fxml");
    }
    public void openLogements(ActionEvent event) {
        SceneManager.switchScene("Bien/ListeBien.fxml");
    }

    public void openLocataires(ActionEvent event) {
        SceneManager.switchScene("Locataire/ListeLocataires.fxml");
    }

    public void openBatiments(ActionEvent event) {
        SceneManager.switchScene("Batîment/ListeBatiment.fxml");
    }

    public void openFiscalite(ActionEvent event) {
        SceneManager.switchScene("Fiscalité/Fiscalité.fxml");
    }

    public void openLocations(ActionEvent event) {
        SceneManager.switchScene("Location/ListeLocation.fxml");
    }

    public void openDocuments(ActionEvent event) {
        SceneManager.switchScene("Locataire/ListeDocuments.fxml");
    }
}
