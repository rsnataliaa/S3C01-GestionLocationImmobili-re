package controller;

import javafx.event.ActionEvent;
import utils.SceneManager;

public class AnnulerController {
    public void annuler(ActionEvent event) {
        SceneManager.goBack();
    }
}
