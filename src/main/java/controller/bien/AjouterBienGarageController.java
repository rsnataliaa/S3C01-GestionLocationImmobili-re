package controller.bien;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
import modele.Garage;
import modele.dao.DaoBien;
import modele.dao.DaoGarage;
import modele.dao.DaoLogement;
import utils.SceneManager;

import java.sql.SQLException;

public class AjouterBienGarageController extends AjouterBienController {

    private DaoGarage daoGarage;
    private Garage garage;
    @FXML
    private TextField accesField;

    public AjouterBienGarageController() {
        super();
        daoGarage = new DaoGarage();
    }

    public void initialize() {
        super.initialize();
    }

    @FXML
    public void ajouterBien(ActionEvent actionEvent) {
        try {
            garage = new Garage(getBien(),null);
            garage.setAcces(accesField.getText());
            daoBien.create(getBien());
            daoGarage.create(garage);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (IllegalArgumentException e) {
            SceneManager.showErrorDialog(e.getMessage());
        }
        SceneManager.switchScene("Bien/ListeBien.fxml");
    }
}