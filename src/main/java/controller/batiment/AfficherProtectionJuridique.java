package controller.batiment;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import modele.Assurance;
import modele.ProtectionJuridique;
import modele.dao.DaoProtectionJuridique;
import modele.dao.requetes.RequeteSelectAssurancesByBatiment;
import modele.dao.requetes.RequeteSelectProtectionJuridiqueById;
import utils.SceneManager;

import java.sql.Date;
import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;


public class AfficherProtectionJuridique {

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
    public Button afficherPJPrecButton;
    public TextField augValeurField;

    private DaoProtectionJuridique daoPJ;

    private ProtectionJuridique pj;
    @FXML
    public void initialize() {
        daoPJ = new DaoProtectionJuridique();
    }

    /**
     * Permet de définir la protection juridique précédente avant de lancer la page.
     */
    public void setProtecJuridique(ProtectionJuridique pjParam) {
        this.pj = pjParam;
        if (pj.getIDProtectionJuridiquePrecedente() == null) {
            afficherPJPrecButton.setDisable(true);
        }
        initializeFields();
    }

    private void initializeFields() {
        if (pj != null) {
            IDField.setText(pj.getIDProtectionJuridique());
            nbLogementsField.setText(String.valueOf(pj.getNbProtectionJuridique()));
            valeurField.setText(String.valueOf(pj.getValeurPJ()));
            augValeurField.setText(String.valueOf(pj.getAugmentationProtectionJuridique()));
            datePJPicker.setValue(Date.valueOf(pj.getDatePJ()).toLocalDate());
        }
    }


    public void modifierPJ(ActionEvent actionEvent) {
        try {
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

            pj.setIDProtectionJuridique(IDField.getText());
            pj.setValeurProtectionJuridique(Float.parseFloat(valeurField.getText()));
            pj.setNbProtectionJuridique(Integer.parseInt(nbLogementsField.getText()));
            pj.setDatePJ(String.valueOf(datePJPicker.getValue()));
            daoPJ.update(pj);

            // Retour à la scène précédente
            SceneManager.switchScene("Batiment/AjouterAssurance.fxml");
        } catch (SQLException e) {
            SceneManager.showErrorDialog("Erreur lors de l'ajout de la protection juridique : " + e.getMessage());
        } catch (NumberFormatException e) {
            SceneManager.showErrorDialog("Les champs 'valeur' et 'nombre de logements' doivent être des nombres valides.");
        }
    }

    public void supprimerPJ(ActionEvent actionEvent) {
        try {
            daoPJ.delete(pj);
            SceneManager.switchScene("Batiment/ListeBatiment.fxml");
        } catch (SQLException e) {
            SceneManager.showErrorDialog(e.getMessage());
        }
    }

    public void afficherPJPrec(ActionEvent actionEvent) {
        SceneManager.switchScene("Batiment/AfficherProtectionJuridique.fxml", controller -> {
            if (controller instanceof AfficherProtectionJuridique) {
                try {
                    ((AfficherProtectionJuridique) controller).setProtecJuridique(daoPJ.findById(new RequeteSelectProtectionJuridiqueById(), pj.getIDProtectionJuridiquePrecedente()));
                } catch (SQLException e) {
                    SceneManager.showErrorDialog(e.getMessage());
                }
            }
        });
    }
}
