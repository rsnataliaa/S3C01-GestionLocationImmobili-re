package controller;

import javafx.event.ActionEvent;
import javafx.scene.input.MouseEvent;
import utils.SceneManager;

public class SideMenuController {

    public void openAccueil(MouseEvent event) {
        SceneManager.switchScene("Accueil.fxml");
    }

    public void openLogements(ActionEvent event) {
        SceneManager.switchScene("Bien/ListeBien.fxml");
    }

    public void openLocataires(ActionEvent event) {
        SceneManager.switchScene("Locataire/ListeLocataires.fxml");
    }

    public void openLocations(ActionEvent event) {
        SceneManager.switchScene("Location/ListeLocations.fxml");
    }

    public void openBatiments(ActionEvent event) {
        SceneManager.switchScene("Batiment/ListeBatiment.fxml");
    }

    public void openFiscalite(ActionEvent event) {
        SceneManager.switchScene("Fiscalite/Fiscalité.fxml");
    }

    public void openDocuments(ActionEvent event) {
        SceneManager.switchScene("Locataire/ListeDocuments.fxml");
    }
}