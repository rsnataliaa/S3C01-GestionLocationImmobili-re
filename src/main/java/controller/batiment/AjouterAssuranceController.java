package controller.batiment;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import modele.Assurance;
import modele.Batiment;
import modele.ProtectionJuridique;
import modele.dao.DaoAssurance;
import modele.dao.DaoBatiment;
import modele.dao.DaoModele;
import modele.dao.DaoProtectionJuridique;
import modele.dao.requetes.RequeteSelectBatimentById;
import modele.dao.requetes.RequeteSelectProtectionJuridiqueById;
import org.controlsfx.control.ToggleSwitch;
import utils.SceneManager;

import java.sql.SQLException;
import java.util.stream.Collectors;

public class AjouterAssuranceController {

    @FXML
    public DatePicker dateAssurancePicker;
    @FXML
    public TextField primeField;
    @FXML
    public ComboBox<String> assurancePrecComboBox;
    @FXML
    public TextField numContratField;
    @FXML
    public ComboBox<String> batimentComboBox;
    @FXML
    public ComboBox<String> pjComboBox;
    @FXML
    public ToggleSwitch actifSwitch;
    public TextField quotiteField;

    private DaoAssurance daoAssurance;
    private DaoProtectionJuridique daoPJ;
    private DaoBatiment daoBatiment;

    private String assurancePrecDefaut; // Variable pour stocker l'assurance précédente sélectionnée

    @FXML
    private void initialize() {
        daoAssurance = new DaoAssurance();
        daoPJ = new DaoProtectionJuridique();
        daoBatiment = new DaoBatiment();
        try {
            // Charger les données dans les ComboBox
            batimentComboBox.getItems().addAll(daoBatiment.findAll().stream()
                    .map(Batiment::getIDBatiment)
                    .collect(Collectors.toList()));
            pjComboBox.getItems().addAll(daoPJ.findAll().stream()
                    .map(ProtectionJuridique::getIDProtectionJuridique)
                    .collect(Collectors.toList()));
            assurancePrecComboBox.getItems().addAll(daoAssurance.findAll().stream()
                    .map(Assurance::getNumContrat)
                    .collect(Collectors.toList()));

            // Pré-sélectionner l'assurance précédente si définie
            if (assurancePrecDefaut != null) {
                assurancePrecComboBox.setValue(assurancePrecDefaut);
            }
        } catch (SQLException e) {
            SceneManager.showErrorDialog("Erreur lors du chargement des données : " + e.getMessage());
        }
    }

    @FXML
    public void ajouterAssurance(ActionEvent actionEvent) {
        try {
            ProtectionJuridique pj = daoPJ.findById(new RequeteSelectProtectionJuridiqueById(), pjComboBox.getValue());
            Batiment bat = daoBatiment.findById(new RequeteSelectBatimentById(), batimentComboBox.getValue());

            // Validation des champs obligatoires
            if (numContratField.getText().isEmpty()) {
                SceneManager.showErrorDialog("Le numéro de contrat est obligatoire.");
                return;
            }
            if (primeField.getText().isEmpty()) {
                SceneManager.showErrorDialog("La prime est obligatoire.");
                return;
            }
            if (pj == null) {
                SceneManager.showErrorDialog("La protection juridique est obligatoire.");
                return;
            }
            if (dateAssurancePicker.getValue() == null) {
                SceneManager.showErrorDialog("La date de début de l'assurance est obligatoire.");
                return;
            }
            if (bat == null) {
                SceneManager.showErrorDialog("Le bâtiment est obligatoire.");
                return;
            }
            if (quotiteField.getText().isEmpty()) {
                SceneManager.showErrorDialog("La quotite de jurisprudence de l'assurance est obligatoire.");
                return;
            }
            // Récupérer les valeurs des champs
            String numContrat = numContratField.getText();
            Float prime = Float.valueOf(primeField.getText());
            String date = String.valueOf(dateAssurancePicker.getValue());
            String assurancePrec = assurancePrecComboBox.getValue(); // Peut être null
            Float quotiteJurisprudence = Float.valueOf(quotiteField.getText());
            Assurance assurance = new Assurance(numContrat, prime, pj, quotiteJurisprudence, date, bat, assurancePrec);
            assurance.setAssuranceActifON(actifSwitch.isSelected());
            // Créer et enregistrer l'assurance
            daoAssurance.create(assurance);

            // Revenir à la liste des bâtiments
            SceneManager.switchScene("Batiment/ListeBatiment.fxml");
        } catch (SQLException e) {
            SceneManager.showErrorDialog("Erreur lors de l'ajout de l'assurance : " + e.getMessage());
        } catch (NumberFormatException e) {
            SceneManager.showErrorDialog("La prime doit être un nombre valide.");
        }
    }

    @FXML
    public void ajouterPj(ActionEvent actionEvent) {
        SceneManager.switchScene("Batiment/AjouterProtectionJuridique.fxml");
    }
}
