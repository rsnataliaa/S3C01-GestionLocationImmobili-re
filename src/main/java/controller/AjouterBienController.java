package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.input.MouseEvent;
import utils.SceneManager;

public class AjouterBienController {
    @FXML
    public void annulerAjout(ActionEvent event) {
        System.out.println("Annuler");
        SceneManager.goBack();
    }
}
