package controller;

import javafx.event.ActionEvent;
import utils.SceneManager;

public class ListeLocationController {
    public void openAjouterLocation(ActionEvent actionEvent) {
        SceneManager.switchScene("Location/AjouterLocation.fxml");
    }
}
