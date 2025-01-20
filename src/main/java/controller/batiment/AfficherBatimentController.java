package controller.batiment;

import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import modele.Batiment;
import modele.dao.DaoBatiment;
import org.controlsfx.control.ToggleSwitch;
import utils.SceneManager;

import java.sql.Date;
import java.sql.SQLException;

public class AfficherBatimentController {

    private Batiment batiment;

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
    @FXML
    private ToggleSwitch actifSwitch;

    private DaoBatiment daoBatiment;

    public AfficherBatimentController() {
        daoBatiment=new DaoBatiment();
    }

    public void setBatiment(Batiment batiment) {
        this.batiment = batiment;
        initializeFields();
    }

    @FXML
    private void initialize() {

    }

    private void initializeFields() {
        if (batiment != null) {
            IDField.setText(batiment.getIDBatiment());
            adresseField.setText(batiment.getAdresse());
            villeField.setText(batiment.getVille());
            CPField.setText(batiment.getCodePostal());
            actifSwitch.setSelected(batiment.getBatActifON());
            dateDeConstructionPicker.setValue(Date.valueOf(batiment.getDateConstruction()).toLocalDate());
        }
    }

    @FXML
    public void modifierBatiment() {
        String ID = IDField.getText();
        String adresse = adresseField.getText();
        String ville = villeField.getText();
        String CP = CPField.getText();
        String dateDeConstruction = dateDeConstructionPicker.getValue().toString();
        Batiment batiment = new Batiment(ID,adresse,CP , ville, dateDeConstruction );
        batiment.setBatActifON(actifSwitch.isSelected());
        System.out.println(dateDeConstruction);
        try {
            daoBatiment.update(batiment);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        SceneManager.switchScene("Batiment/ListeBatiment.fxml");
    }

    @FXML
    public void afficherAssurance() {
        SceneManager.switchScene("Batiment/Assurance.fxml");
    }

    public void afficherChargeBatiment() {
        SceneManager.switchScene("Fiscalite/ChargeBatiment.fxml");
    }
}
