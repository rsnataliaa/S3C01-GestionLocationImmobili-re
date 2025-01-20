package controller.batiment;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import modele.Assurance;
import modele.dao.DaoAssurance;
import modele.dao.requetes.RequeteSelectAssuranceById;
import org.controlsfx.control.ToggleSwitch;
import utils.SceneManager;

import java.sql.Date;
import java.sql.SQLException;

public class AfficherAssuranceController {

    @FXML
    public TextField numContratField;
    @FXML
    public TextField primeField;
    @FXML
    public TextField quotiteField;
    @FXML
    public TextField montantQuotiteField;
    @FXML
    public TextField totalAssuranceField;
    @FXML
    public DatePicker dateAssurancePicker;
    @FXML
    public TextField augTotalField;
    @FXML
    public ToggleSwitch actifSwitch;
    @FXML
    public Button assurancePrecButton;

    private final DaoAssurance daoAssurance;
    private Assurance assurance;

    public AfficherAssuranceController() {
        daoAssurance = new DaoAssurance();
    }

    public void setAssurance(String numContrat) {
        try {
            assurance = daoAssurance.findById(new RequeteSelectAssuranceById(), numContrat);
            if (assurance != null) {
                initializeFields();
            } else {
                SceneManager.showErrorDialog("Aucune assurance trouvée pour le numéro de contrat : " + numContrat);
            }
        } catch (SQLException e) {
            SceneManager.showErrorDialog("Erreur lors du chargement de l'assurance : " + e.getMessage());
        }
    }

    private void initializeFields() {
        if (assurance != null) {
            numContratField.setText(assurance.getNumContrat());
            primeField.setText(String.valueOf(assurance.getPrime()));
            dateAssurancePicker.setValue(Date.valueOf(assurance.getDateContrat()).toLocalDate());
            quotiteField.setText(String.valueOf(assurance.getQuotiteJurisprudence()));
            montantQuotiteField.setText(String.valueOf(assurance.getMontantQuotite()));
            totalAssuranceField.setText(String.valueOf(assurance.getTotal()));
            augTotalField.setText(String.valueOf(assurance.getAugmentationTotale()));
            actifSwitch.setSelected(assurance.getAssuranceActifON());
            assurancePrecButton.setDisable(assurance.getNumAssurancePrec() == null);
        }
    }

    @FXML
    public void modifierAssurance(ActionEvent actionEvent) {
        try {
            if (primeField.getText().isEmpty()) {
                SceneManager.showErrorDialog("La prime est obligatoire.");
                return;
            }
            if (dateAssurancePicker.getValue() == null) {
                SceneManager.showErrorDialog("La date de début de l'assurance est obligatoire.");
                return;
            }
            if (quotiteField.getText().isEmpty()) {
                SceneManager.showErrorDialog("La quotite de jurisprudence est obligatoire.");
                return;
            }

            assurance.setPrime(Float.parseFloat(primeField.getText()));
            assurance.setDateContrat(String.valueOf(dateAssurancePicker.getValue()));
            assurance.setQuotiteJurisprudence(Float.parseFloat(quotiteField.getText()));
            assurance.setAssuranceActifON(actifSwitch.isSelected());
            daoAssurance.update(assurance);
            SceneManager.switchScene("Batiment/ListeBatiment.fxml");
        } catch (SQLException e) {
            SceneManager.showErrorDialog("Erreur lors de la mise à jour : " + e.getMessage());
        } catch (NumberFormatException e) {
            SceneManager.showErrorDialog("Les champs numériques doivent contenir des nombres valides.");
        }
    }

    @FXML
    public void afficherAssurancePrec(ActionEvent actionEvent) {
        SceneManager.switchScene("Batiment/AfficherAssurance.fxml", controller -> {
            if (controller instanceof AfficherAssuranceController) {
                ((AfficherAssuranceController) controller).setAssurance(assurance.getNumAssurancePrec());
            }
        });
    }

    public void afficherPJ(ActionEvent actionEvent) {
        SceneManager.switchScene("Batiment/AfficherProtectionJuridique.fxml", controller -> {
            if (controller instanceof AfficherProtectionJuridique) {
                ((AfficherProtectionJuridique) controller).setProtecJuridique(assurance.getProtectionJuridique());
            }
        });
    }

    public void afficherBatiment(ActionEvent actionEvent) {
        SceneManager.switchScene("Batiment/AfficherBatiment.fxml", controller -> {
            if (controller instanceof AfficherBatimentController) {
                ((AfficherBatimentController) controller).setBatiment(assurance.getBatiment());
            }
        });
    }

    @FXML
    public void supprimerAssurance(ActionEvent actionEvent) {
        try {
            daoAssurance.delete(assurance);
            SceneManager.switchScene("Batiment/ListeBatiment.fxml");
        } catch (SQLException e) {
            SceneManager.showErrorDialog("Erreur lors de la suppression : " + e.getMessage());
        }
    }
}
