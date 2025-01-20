package controller.locataire;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import modele.Locataire;
import modele.dao.DaoLocataire;
import org.controlsfx.control.ToggleSwitch;
import utils.SceneManager;

import java.sql.SQLException;

public class AjouterLocataireController {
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

    @FXML
    private void initialize() {
        daoLocataire = new DaoLocataire();
    }

    @FXML
    public void ajouterLocataire(ActionEvent actionEvent) {
        // Récupération des données des champs
        String id = IDField.getText();
        String nom = nomField.getText();
        String prenom = prenomField.getText();
        String dateNaissance = String.valueOf(datenaissancePicker.getValue());
        String tel = telField.getText();
        String email = adressemailField.getText();
        String lieuNaissance = lieunaissanceField.getText();
        String adresse = adresseField.getText();
        String ville = villeField.getText();
        String codePostal = CPField.getText();

        // Détermination de la civilité
        String civilite = mRadioButton.isSelected() ? "H" : (mmeRadioButton.isSelected() ? "F" : "");

        // Validation des champs obligatoires
        if (nom.isEmpty() || prenom.isEmpty() || dateNaissance == null || adresse.isEmpty() || codePostal.isEmpty() || civilite.isEmpty()) {
            System.out.println("Veuillez remplir tous les champs obligatoires.");
            return;
        }

        // Création du locataire
        try {
            Locataire locataire = new Locataire(id, nom, prenom, adresse, codePostal, ville, dateNaissance, tel, email, lieuNaissance, civilite);
            daoLocataire.create(locataire);
            System.out.println("Locataire ajouté avec succès !");

            // Passage à une nouvelle scène
            SceneManager.switchScene("locataire/ListeLocataires.fxml");
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Erreur lors de l'ajout du locataire.");
        }
    }
}
