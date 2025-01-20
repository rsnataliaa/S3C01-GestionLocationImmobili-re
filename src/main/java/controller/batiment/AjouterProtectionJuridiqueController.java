package controller.batiment;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import modele.ProtectionJuridique;
import modele.dao.DaoProtectionJuridique;
import utils.SceneManager;

import java.sql.SQLException;
import java.util.stream.Collectors;

public class AjouterProtectionJuridiqueController {

    @FXML
    public TextField valeurField;
    @FXML
    public TextField nbLogementsField;
    @FXML
    public TextField IDField;
    @FXML
    public ComboBox<String> pjPrecComboBox;
    @FXML
    public DatePicker datePJPicker;

    private DaoProtectionJuridique daoPJ;

    private String pjPrecDefaut; // Variable pour stocker la protection juridique précédente sélectionnée

    @FXML
    public void initialize() {
        daoPJ = new DaoProtectionJuridique();
        try {
            // Charger les données dans la ComboBox
            pjPrecComboBox.getItems().addAll(daoPJ.findAll().stream()
                    .map(ProtectionJuridique::getIDProtectionJuridique)
                    .collect(Collectors.toList()));

            // Pré-sélectionner la protection juridique précédente si définie
            if (pjPrecDefaut != null) {
                pjPrecComboBox.setValue(pjPrecDefaut);
            }
        } catch (SQLException e) {
            SceneManager.showErrorDialog("Erreur lors du chargement des données : " + e.getMessage());
        }
    }

    /**
     * Permet de définir la protection juridique précédente avant de lancer la page.
     */
    public void setProtectionJuridiquePrec(String pjPrec) {
        this.pjPrecDefaut = pjPrec;
    }

    @FXML
    public void ajouterPJ(ActionEvent actionEvent) {
        try {
            // Validation des champs obligatoires
            if (IDField.getText().isEmpty()) {
                SceneManager.showErrorDialog("L'ID de la protection juridique est obligatoire.");
                return;
            }
            if (valeurField.getText().isEmpty()) {
                SceneManager.showErrorDialog("La valeur de la protection juridique est obligatoire.");
                return;
            }
            if (nbLogementsField.getText().isEmpty()) {
                SceneManager.showErrorDialog("Le nombre de logements est obligatoire.");
                return;
            }
            if (datePJPicker.getValue() == null) {
                SceneManager.showErrorDialog("La date de début de la protection juridique est obligatoire.");
                return;
            }

            // Récupérer les valeurs des champs
            String ID = IDField.getText();
            Float valeur = Float.parseFloat(valeurField.getText());
            Integer nbLogements = Integer.parseInt(nbLogementsField.getText());
            String date = String.valueOf(datePJPicker.getValue());
            String pjPrec = pjPrecComboBox.getValue(); // Peut être null

            // Créer l'objet ProtectionJuridique
            ProtectionJuridique pj = new ProtectionJuridique(ID, valeur, nbLogements, date, pjPrec);

            // Ajouter la protection juridique
            daoPJ.create(pj);

            // Retour à la scène précédente
            SceneManager.switchScene("Batiment/AjouterAssurance.fxml");
        } catch (SQLException e) {
            SceneManager.showErrorDialog("Erreur lors de l'ajout de la protection juridique : " + e.getMessage());
        } catch (NumberFormatException e) {
            SceneManager.showErrorDialog("Les champs 'valeur' et 'nombre de logements' doivent être des nombres valides.");
        }
    }
}
