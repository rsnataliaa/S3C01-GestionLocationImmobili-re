package controller.location;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import modele.Bail;
import modele.Bien;
import modele.Location;
import modele.dao.*;
import modele.dao.requetes.RequeteSelectBailById;
import modele.dao.requetes.RequeteSelectBienById;
import modele.dao.requetes.RequeteSelectLocataireById;
import modele.dao.requetes.RequeteSelectLocationById;
import org.controlsfx.control.ToggleSwitch;
import utils.SceneManager;
import javafx.event.ActionEvent;

import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;

public class AfficherLocationController {

    private Location location;
    private DaoLocation daoLocation;
    private DaoLocataire daoLocataire;

    @FXML
    private TextField IDContrat;
    @FXML
    private ToggleSwitch paiementAJour;
    @FXML
    private DatePicker DateSignatureBail;
    @FXML
    private DatePicker DateFinBail;
    @FXML
    private TextField LoyerTTC;
    @FXML
    private TextField IndiceInitial;
    @FXML
    private TextField Caution;
    @FXML
    private TextField ValeurProvisionInitiale;
    @FXML
    private ComboBox Locataire;
    @FXML
    private ComboBox Bien;
    @FXML
    private ComboBox Bail;

    /*
    Manque le statut,... (les selects comboBox)
     */

    public void setLocation(Location location) {
        this.location = location;
        initializeFields();
    }

    @FXML
    private void initialize() {
        daoLocation = new DaoLocation();
        daoLocataire = new DaoLocataire();
    }

    private void initializeFields() {
        if (location != null) {
            IDContrat.setText(location.getIDContrat());
            paiementAJour.setSelected(location.getBailActifON());
            DateSignatureBail.setValue(Date.valueOf(location.getDateSignatureBail()).toLocalDate());
            DateFinBail.setValue(Date.valueOf(location.getDateFinBail()).toLocalDate());
            LoyerTTC.setText(String.valueOf(location.getLoyerTTC()));
            IndiceInitial.setText(String.valueOf(location.getIndiceInitial()));
            Caution.setText(String.valueOf(location.getCaution()));
            ValeurProvisionInitiale.setText(String.valueOf(location.getValeurProvisionInitiale()));
        }
    }

    @FXML
    public void updateLocation() {
        String idContrat = IDContrat.getText();
        Float loyer = LoyerTTC.getText() != null && !LoyerTTC.getText().isEmpty() ? Float.parseFloat(LoyerTTC.getText()) : 0f;
        Float caution = Caution.getText() != null && !Caution.getText().isEmpty() ? Float.parseFloat(Caution.getText()) : 0f;
        int indiceInitial = IndiceInitial.getText() != null && !IndiceInitial.getText().isEmpty() ? Integer.parseInt(IndiceInitial.getText()) : 0;
        String dateSignatureBail = DateSignatureBail.getValue() != null ? DateSignatureBail.getValue().toString() : null;
        String dateFinBail = DateFinBail.getValue() != null ? DateFinBail.getValue().toString() : null;
        Float valeurProvInit = ValeurProvisionInitiale.getText() != null && !ValeurProvisionInitiale.getText().isEmpty() ? Float.parseFloat(ValeurProvisionInitiale.getText()) : 0f;

        try {
            Location existingLocation = daoLocation.findById(new RequeteSelectLocationById(), idContrat);
            if (existingLocation == null) {
                throw new IllegalArgumentException("Location not found for ID: " + idContrat);
            }

            Bien bien = new DaoBien().findById(new RequeteSelectBienById(), String.valueOf(Bien.getValue()));

            Bail bail = new DaoBail().findById(new RequeteSelectBailById(), String.valueOf(Bail.getValue()));

            Location updatedLocation = new Location(
                    bail,
                    dateFinBail,
                    existingLocation.getDateDernierLoyer(),
                    existingLocation.getPaiementAEffectuer(),
                    existingLocation.getLocataire()
            );
            updatedLocation.setPaiementAJour(paiementAJour.isSelected());

            daoLocation.update(updatedLocation);

        } catch (SQLException e) {
            System.err.println("Failed to update location: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    public void insertLocation(MouseEvent mouseEvent) {
        // Step 1: Initialize variables
        String idContrat = IDContrat.getText();
        Float loyer, caution, valeurProvInit;
        int indiceInitial;
        String dateSignatureBail, dateFinBail;

        try {
            // Step 2: Validate and parse TextFields
            if (IDContrat.getText() == null || IDContrat.getText().isEmpty()) {
                System.err.println("IDContrat is required.");
                return;
            }

            loyer = parseFloatField(LoyerTTC, "LoyerTTC");
            caution = parseFloatField(Caution, "Caution");
            valeurProvInit = parseFloatField(ValeurProvisionInitiale, "ValeurProvisionInitiale");
            indiceInitial = parseIntegerField(IndiceInitial, "IndiceInitial");

            if (DateSignatureBail.getValue() == null || DateFinBail.getValue() == null) {
                System.err.println("DateSignatureBail and DateFinBail are required.");
                return;
            }
            dateSignatureBail = DateSignatureBail.getValue().toString();
            dateFinBail = DateFinBail.getValue().toString();

            // Step 3: Validate ComboBox selections
            if (Bien.getValue() == null || Bail.getValue() == null || Locataire.getValue() == null) {
                System.err.println("Please select valid values for Bien, Bail, and Locataire.");
                return;
            }

            Bien bien = new DaoBien().findById(new RequeteSelectBienById(), String.valueOf(Bien.getValue()));
            Bail bail = new DaoBail().findById(new RequeteSelectBailById(), String.valueOf(Bail.getValue()));
            if (bien == null || bail == null) {
                System.err.println("Bien or Bail not found in the database.");
                return;
            }

            // Step 4: Create the Location object
            Location newLocation = new Location(
                    bail,
                    dateFinBail,
                    String.valueOf(LocalDate.now()), // DateDernierLoyer
                    0.0f, // PaiementAEffectuer
                    new DaoLocataire().findById(new RequeteSelectLocataireById(), String.valueOf(Locataire.getValue()))
            );
            newLocation.setPaiementAJour(paiementAJour.isSelected());

            // Step 5: Insert into the database
            daoLocation.create(newLocation);
            System.out.println("Location inserted successfully!");

        } catch (NumberFormatException e) {
            System.err.println("Invalid numeric input: " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Utility method to parse a float from a TextField with validation.
     */
    private Float parseFloatField(TextField field, String fieldName) {
        if (field.getText() == null || field.getText().isEmpty()) {
            throw new NumberFormatException(fieldName + " is required.");
        }
        try {
            return Float.parseFloat(field.getText());
        } catch (NumberFormatException e) {
            throw new NumberFormatException("Invalid input for " + fieldName + ": " + field.getText());
        }
    }

    /**
     * Utility method to parse an integer from a TextField with validation.
     */
    private int parseIntegerField(TextField field, String fieldName) {
        if (field.getText() == null || field.getText().isEmpty()) {
            throw new NumberFormatException(fieldName + " is required.");
        }
        try {
            return Integer.parseInt(field.getText());
        } catch (NumberFormatException e) {
            throw new NumberFormatException("Invalid input for " + fieldName + ": " + field.getText());
        }
    }



    @FXML
    public void afficherBien() {
        SceneManager.switchScene("Bien/Bien.fxml");
    }

    @FXML
    public void afficherLocataire() {
        SceneManager.switchScene("Locataire/Locataire.fxml");
    }

    @FXML
    public void afficherChargeLocation() {
        SceneManager.switchScene("ChargeLocation/ChargeLocation.fxml");
    }

    @FXML
    public void afficherDocuments() {
        SceneManager.switchScene("Documents/Documents.fxml");
    }
}
