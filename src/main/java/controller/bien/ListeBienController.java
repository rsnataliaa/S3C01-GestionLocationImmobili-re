package controller.bien;

import javafx.event.ActionEvent;
import utils.SceneManager;

public class ListeBienController {
    public void openAjouterLogement(ActionEvent actionEvent) {
        SceneManager.switchScene("Bien/AjouterBienLogement.fxml");
    }
}
