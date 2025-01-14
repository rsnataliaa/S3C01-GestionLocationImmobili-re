package controller.batiment;

import javafx.event.ActionEvent;
import utils.SceneManager;

public class ListeBatimentController {
    public void openAjouterBatiment(ActionEvent actionEvent) {
        SceneManager.switchScene("Batiment/AjouterBatiment.fxml");
    }
}
