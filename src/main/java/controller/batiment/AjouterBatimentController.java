package controller.batiment;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import modele.Batiment;
import modele.dao.Dao;
import modele.dao.DaoBatiment;
import org.controlsfx.control.ToggleSwitch;
import utils.SceneManager;

import java.sql.SQLException;

public class AjouterBatimentController {
    @FXML
    private TextField IDField;
    @FXML
    private TextField adresseField;
    @FXML
    private TextField villeField;
    @FXML
    private TextField CPField;
    @FXML
    private DatePicker dateDeConstructionPicker;
    private DaoBatiment daoBatiment;

    @FXML
    private ToggleSwitch actifSwitch;

    @FXML
    private void initialize() {
        daoBatiment = new DaoBatiment();
    }

    @FXML
    public void ajouterBatiment(ActionEvent actionEvent) {
        String ID = IDField.getText();
        String adresse = adresseField.getText();
        String ville = villeField.getText();
        String CP = CPField.getText();
        String dateDeConstruction = dateDeConstructionPicker.getValue().toString();
        Batiment batiment = new Batiment(ID,adresse,CP , ville, dateDeConstruction );
        batiment.setBatActifON(actifSwitch.isSelected());
        System.out.println(dateDeConstruction);
        try {
            daoBatiment.create(batiment);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        SceneManager.switchScene("Batiment/ListeBatiment.fxml");
    }
}
