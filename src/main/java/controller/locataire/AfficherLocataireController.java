package controller.locataire;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import modele.Locataire;
import modele.dao.DaoLocataire;
import utils.SceneManager;
import java.sql.Date;

import java.sql.SQLException;
import java.time.LocalDate;

public class AfficherLocataireController {
    @FXML
    public RadioButton mRadioButton;
    @FXML
    public RadioButton mmeRadioButton;
    @FXML
    public ToggleGroup civiliteGroup;
    @FXML
    private TextField IDField;
    @FXML
    private TextField nomField;
    @FXML
    private TextField prenomField;
    @FXML
    private DatePicker datenaissancePicker;
    @FXML
    private TextField telField;
    @FXML
    private TextField adressemailField;
    @FXML
    private TextField lieunaissanceField;
    @FXML
    private TextField adresseField;
    @FXML
    private TextField villeField;
    @FXML
    private TextField CPField;

    private DaoLocataire daoLocataire;
    private Locataire locataire;

    public AfficherLocataireController() {
        daoLocataire = new DaoLocataire();
    }

    public void setLocataire(Locataire locataire) {
        this.locataire = locataire;
        initializeFields();
    }

    @FXML
    private void initialize() {
        // Any additional initialization can be placed here if needed
    }

    private void initializeFields() {
        if (locataire != null) {
            IDField.setText(String.valueOf(locataire.getIDLocataire()));
            nomField.setText(locataire.getNom());
            prenomField.setText(locataire.getPrenom());
            datenaissancePicker.setValue(Date.valueOf(locataire.getDateNaissance()).toLocalDate());
            telField.setText(locataire.getNumTelephone());
            adressemailField.setText(locataire.getEmail());
            lieunaissanceField.setText(locataire.getLieuNaissance());
            adresseField.setText(locataire.getAdresse());
            villeField.setText(locataire.getVille());
            CPField.setText(locataire.getCodePostal());

            // Set civilité group based on locataire's information
            if (locataire.getCivilite().equalsIgnoreCase("M")) {
                civiliteGroup.selectToggle(mRadioButton);
            } else if (locataire.getCivilite().equalsIgnoreCase("Mme")) {
                civiliteGroup.selectToggle(mmeRadioButton);
            }
        }
    }

    @FXML
    public void modifierLocataire() {
        try {
            String id = IDField.getText();
            String nom = nomField.getText();
            String prenom = prenomField.getText();
            String dateNaissance = String.valueOf(datenaissancePicker.getValue());
            String tel = telField.getText();
            String mail = adressemailField.getText();
            String lieuNaissance = lieunaissanceField.getText();
            String adresse = adresseField.getText();
            String ville = villeField.getText();
            String codePostal = CPField.getText();
            String civilite = (civiliteGroup.getSelectedToggle() == mRadioButton) ? "M" : "Mme";

            Locataire updatedLocataire =new Locataire(id, civilite, nom, prenom, dateNaissance, tel, mail, lieuNaissance, adresse, ville, codePostal);
            daoLocataire.update(updatedLocataire);

            SceneManager.switchScene("locataire/ListeLocataire.fxml");
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (NumberFormatException e) {
            System.out.println("Erreur de conversion des données. Veuillez vérifier les champs ID et autres entrées numériques.");
        }
    }
}
