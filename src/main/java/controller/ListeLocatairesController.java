package controller;

import javafx.event.ActionEvent;
import javafx.scene.input.MouseEvent;
import utils.SceneManager;

public class ListeLocatairesController {
    public void openAjouterLocataire(ActionEvent actionEvent) {
        SceneManager.switchScene("Locataire/AjouterLocataire.fxml");
    }
}
