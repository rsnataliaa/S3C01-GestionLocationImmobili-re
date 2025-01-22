package controller.batiment;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import modele.Assurance;
import modele.Batiment;
import modele.ChargeBatiment;
import modele.dao.DaoAssurance;
import modele.dao.DaoBatiment;
import modele.dao.requetes.RequeteSelectAssurancesByBatiment;
import org.controlsfx.control.ToggleSwitch;
import utils.SceneManager;

import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

public class AfficherBatimentController {

    @FXML
    public TableView<Assurance> assuranceTable;
    @FXML
    public TableView<ChargeBatiment> chargeBatTable;

    @FXML
    public TableColumn<Assurance, String> numContratColumn;
    @FXML
    public TableColumn<Assurance, String> totalColumn;
    @FXML
    public TableColumn<Assurance, String> augTotalColumn;
    @FXML
    public TableColumn<Assurance, Float> augPJColumn;
    @FXML
    public TableColumn<Assurance, String> contratPrecColumn;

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

    private Batiment batiment;

    private final DaoBatiment daoBatiment;
    private final DaoAssurance daoAssurance;

    public AfficherBatimentController() {
        daoBatiment = new DaoBatiment();
        daoAssurance = new DaoAssurance();
    }

    public void setBatiment(Batiment batiment) {
        this.batiment = batiment;
        initializeFields();
    }

    @FXML
    private void initialize() {
        numContratColumn.setCellValueFactory(new PropertyValueFactory<>("numContrat"));
        totalColumn.setCellValueFactory(cellData -> {
            Float total = cellData.getValue().getTotal();
            return new SimpleStringProperty(total != null ? String.format("%.2f", total) : "N/A");
        });
        augTotalColumn.setCellValueFactory(cellData -> {
            Float augTotal = cellData.getValue().getAugmentationTotale();
            return new SimpleStringProperty(augTotal != null ? String.format("%.2f", augTotal) : "N/A");
        });
        augPJColumn.setCellValueFactory(cellData -> {
            Float augmentationPJ = cellData.getValue().getProtectionJuridique() != null
                    ? cellData.getValue().getProtectionJuridique().getAugmentationProtectionJuridique()
                    : null;
            return new SimpleObjectProperty<>(augmentationPJ);
        });
        contratPrecColumn.setCellValueFactory(cellData -> {
            String contratPrec = cellData.getValue().getNumAssurancePrec();
            return new SimpleStringProperty(contratPrec != null ? contratPrec : "Aucun");
        });

        assuranceTable.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) { // Vérifie qu'il s'agit d'un double-clic
                Assurance selectedAssurance = assuranceTable.getSelectionModel().getSelectedItem();
                if (selectedAssurance != null) {
                    ouvrirAfficherAssurance(selectedAssurance.getNumContrat());
                }
            }
        });
    }

    private void ouvrirAfficherAssurance(String numContrat) {
        SceneManager.switchScene("Batiment/AfficherAssurance.fxml", controller -> {
            if (controller instanceof AfficherAssuranceController) {
                ((AfficherAssuranceController) controller).setAssurance(numContrat);
            }
        });
    }

    private void initializeFields() {
        if (batiment != null) {
            IDField.setText(batiment.getIDBatiment());
            adresseField.setText(batiment.getAdresse());
            villeField.setText(batiment.getVille());
            CPField.setText(batiment.getCodePostal());
            actifSwitch.setSelected(batiment.getBatActifON());
            dateDeConstructionPicker.setValue(Date.valueOf(batiment.getDateConstruction()).toLocalDate());
            try {
                List<Assurance> assurances = daoAssurance.find(new RequeteSelectAssurancesByBatiment(), batiment.getIDBatiment());
                assuranceTable.getItems().setAll(assurances);
            } catch (SQLException e) {
                SceneManager.showErrorDialog("Erreur lors du chargement des assurances : " + e.getMessage());
            }
        }
    }

    @FXML
    public void modifierBatiment() {
        String ID = IDField.getText();
        String adresse = adresseField.getText();
        String ville = villeField.getText();
        String CP = CPField.getText();
        String dateDeConstruction = dateDeConstructionPicker.getValue().toString();
        Batiment batiment = new Batiment(ID, adresse, CP, ville, dateDeConstruction);
        batiment.setBatActifON(actifSwitch.isSelected());
        try {
            daoBatiment.update(batiment);
        } catch (SQLException e) {
            SceneManager.showErrorDialog("Erreur lors de la modification : " + e.getMessage());
        }
        SceneManager.switchScene("Batiment/ListeBatiment.fxml");
    }

    @FXML
    public void ajouterAssurance() {
        SceneManager.switchScene("Batiment/AjouterAssurance.fxml");
    }

    public void ajouterChargeBat(ActionEvent actionEvent) {
        SceneManager.switchScene("Fiscalite/AjouterChargeBatiment.fxml");
    }
}
