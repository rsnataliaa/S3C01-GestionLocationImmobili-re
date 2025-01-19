package controller.bien;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import modele.Batiment;
import modele.Bien;
import modele.dao.DaoBatiment;
import modele.dao.DaoBien;
import modele.dao.requetes.RequeteSelectBatimentById;
import utils.SceneManager;

import java.sql.SQLException;
import java.util.stream.Collectors;

public abstract class AjouterBienController {

    @FXML
    public TextField IDField;
    @FXML
    public RadioButton garageRadioButton;
    @FXML
    public ToggleGroup typeBienGroup;
    @FXML
    public RadioButton logementRadioButton;
    @FXML
    public ComboBox<String> batimentComboBox;
    @FXML
    public ComboBox<String> autresBiensComboBox;
    @FXML
    public ComboBox<String> statutComboBox;
    @FXML
    public TextField surfaceField;
    @FXML
    public TextField complementField;
    @FXML
    public TextField numFiscalField;

    private DaoBien daoBien;
    private DaoBatiment daoBatiment;

    public AjouterBienController() {
        daoBien = new DaoBien();
        daoBatiment = new DaoBatiment();
    }

    @FXML
    public void initialize() {
        // Assurez-vous que les RadioButtons appartiennent au même groupe
        if (typeBienGroup == null) {
            typeBienGroup = new ToggleGroup();
        }
        logementRadioButton.setToggleGroup(typeBienGroup);
        garageRadioButton.setToggleGroup(typeBienGroup);

        try {
            batimentComboBox.getItems().addAll(daoBatiment.findAll().stream().map(Batiment::getIDBatiment).collect(Collectors.toList()));

            statutComboBox.getItems().addAll("Disponible", "Indisponible", "Loué", "EnRenovation");
            autresBiensComboBox.getItems().addAll(daoBien.findAll().stream().map(Bien::getIDBien).collect(Collectors.toList()));
        } catch (SQLException e) {
            e.printStackTrace();
        }

        typeBienGroup.selectedToggleProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                RadioButton selectedRadio = (RadioButton) newValue;
                System.out.println("Bouton sélectionné : " + selectedRadio.getText());
            }
        });
    }

    @FXML
    public void setTypeBien(ActionEvent actionEvent) {
        if (logementRadioButton.isSelected()) {
            SceneManager.switchScene("Bien/AjouterBienLogement.fxml");
        } else {
            SceneManager.switchScene("Bien/AjouterBienGarage.fxml");
        }
    }

    public Bien getBien() {
        String ID = IDField.getText();
        String numFiscal = numFiscalField.getText();
        Float surface = Float.parseFloat(surfaceField.getText());
        String statut = statutComboBox.getValue();
        String complement = complementField.getText();
        try {
            Batiment bat = daoBatiment.findById(new RequeteSelectBatimentById(), batimentComboBox.getValue());
            String bienAssoc = autresBiensComboBox.getValue();
            System.out.println(bienAssoc);
            return new Bien(ID, numFiscal, surface, statut, complement, bat, bienAssoc);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public abstract void ajouterBien(ActionEvent actionEvent);

    @FXML
    public void ajouterBatiment(ActionEvent actionEvent) {
        SceneManager.switchScene("Batiment/AjouterBatiment.fxml");
    }
}
