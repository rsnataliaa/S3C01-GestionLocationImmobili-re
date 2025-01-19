package controller.bien;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import modele.Garage;
import modele.dao.DaoBien;
import modele.dao.DaoLogement;

public class AjouterBienGarageController extends AjouterBienController {

    private DaoBien daoBien;
    private DaoLogement daoLogement;
    private Garage garage;

    public AjouterBienGarageController() {
        super();
        daoLogement = new DaoLogement();
        daoBien = new DaoBien();
        garage = null;
    }

    @FXML
    private TextField accesField;

    @FXML
    public void ajouterBien(ActionEvent actionEvent) {

    }
}