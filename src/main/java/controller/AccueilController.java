package controller;

import javafx.event.ActionEvent;
import javafx.scene.input.MouseEvent;
import utils.SceneManager;

public class AccueilController {

    public void openAjouterLogement(ActionEvent actionEvent) {
        SceneManager.switchScene("Bien/AjouterBienLogementAjouterBienLogement.fxml");
    }

    public void openAjouterLocataire(ActionEvent actionEvent) {
        SceneManager.switchScene("Locataire/AjouterLocataire.fxml");
    }

    public void openAjouterLocation(ActionEvent actionEvent) {
        SceneManager.switchScene("Location/AjouterLocation.fxml");
    }

    public void openAjouterDocument(ActionEvent actionEvent) {
        //SceneManager.switchScene("/Locataire/AjouterDocument.fxml");
    }
}
