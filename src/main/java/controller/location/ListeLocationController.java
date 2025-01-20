package controller.location;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import modele.Bail;
import modele.Locataire;
import modele.Location;
import modele.dao.DaoLocation;
import modele.dao.requetes.RequeteSelectLocationBail;
import org.controlsfx.control.ToggleSwitch;
import utils.SceneManager;

import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

public class ListeLocationController {

    private DaoLocation daoLocation;

    @FXML
    private TableView<Location> locationTable;

    @FXML
    private TableColumn<Location, String> IDContrat;
    @FXML
    private TableColumn<Location, String> DateSignature;
    @FXML
    private TableColumn<Location, String> DateFinBail;
    @FXML
    private TableColumn<Location, Float> LoyerTTC;
    @FXML
    private TableColumn<Location, Float> Provision;
    @FXML
    private TableColumn<Location, Float> CautionTTC;
    @FXML
    private TableColumn<Location, Float> PaiementAEffectuer;
    @FXML
    private TableColumn<Location, String> paiementAJour;

    @FXML
    private ToggleSwitch actifSwitch;

    public void openAjouterLocation(ActionEvent actionEvent) {
        try {
            SceneManager.switchScene("Location/AjouterLocation.fxml");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error loading AjouterLocation.fxml: " + e.getMessage());
        }
    }


    @FXML
    public void initialize() {

        daoLocation = new DaoLocation();
        IDContrat.setCellValueFactory(new PropertyValueFactory<>("IDContrat"));
        DateSignature.setCellValueFactory(new PropertyValueFactory<>("DateSignatureBail"));
        DateFinBail.setCellValueFactory(new PropertyValueFactory<>("DateFinBail"));
        LoyerTTC.setCellValueFactory(new PropertyValueFactory<>("LoyerTTC"));
        Provision.setCellValueFactory(new PropertyValueFactory<>("ValeurProvisionInitiale"));
        CautionTTC.setCellValueFactory(new PropertyValueFactory<>("Caution"));
        PaiementAEffectuer.setCellValueFactory(new PropertyValueFactory<>("PaiementAEffectuer"));
        paiementAJour.setCellValueFactory(cellData -> {
            boolean value = cellData.getValue().getPaiementAJour();
            return new SimpleStringProperty(value ? "O" : "N");
        });


        try {
            List<Location> locations = daoLocation.find(new RequeteSelectLocationBail()).stream()
                    .map(resultSet -> {
                        // Remplir la location avec les données de la base de données
                        Bail bail = new Bail(resultSet.getIDContrat(), resultSet.getLoyerTTC(), resultSet.getCaution(), resultSet.getIndiceInitial(),
                                resultSet.getDateSignatureBail(), resultSet.getValeurProvisionInitiale(), resultSet.getBien());
                        Locataire locataire = new Locataire(resultSet.getLocataire().getIDLocataire(), resultSet.getLocataire().getNom(), resultSet.getLocataire().getPrenom(),
                                resultSet.getLocataire().getAdresse(), resultSet.getLocataire().getCodePostal(), resultSet.getLocataire().getVille(), resultSet.getLocataire().getDateNaissance(),
                                resultSet.getLocataire().getNumTelephone(), resultSet.getLocataire().getEmail(), resultSet.getLocataire().getLieuNaissance(), resultSet.getLocataire().getCivilite());
                        Location loc = new Location(bail, resultSet.getDateFinBail(), resultSet.getDateDernierLoyer(), resultSet.getPaiementAEffectuer(), locataire);
                        loc.setPaiementAJour(resultSet.getPaiementAJour());
                        return loc;
                    })
                    .collect(Collectors.toList());

            if (!locations.isEmpty()) {
                locationTable.setItems(FXCollections.observableArrayList(locations));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        locationTable.setOnMouseClicked((MouseEvent event) -> {
            if (event.getClickCount() == 2) {
                Location location = locationTable.getSelectionModel().getSelectedItem();
                if (location != null) {
                    openLocationDetails(location);
                }
            }
        });
    }

    @FXML
    private void openLocationDetails(Location location) {
        SceneManager.switchScene("Location/Location.fxml", controller -> {
            if (controller instanceof AfficherLocationController) {
                ((AfficherLocationController) controller).setLocation(location);
            }
        });
    }

    @FXML
    private void updateTableLocation(MouseEvent mouseEvent) {
        try {
            List<Location> allLocations = daoLocation.find(new RequeteSelectLocationBail()).stream()
                    .map(resultSet -> {
                        Bail bail = new Bail(resultSet.getIDContrat(), resultSet.getLoyerTTC(), resultSet.getCaution(), resultSet.getIndiceInitial(),
                                resultSet.getDateSignatureBail(), resultSet.getValeurProvisionInitiale(), resultSet.getBien());
                        Locataire locataire = new Locataire(resultSet.getLocataire().getIDLocataire(), resultSet.getLocataire().getNom(), resultSet.getLocataire().getPrenom(),
                                resultSet.getLocataire().getAdresse(), resultSet.getLocataire().getCodePostal(), resultSet.getLocataire().getVille(), resultSet.getLocataire().getDateNaissance(),
                                resultSet.getLocataire().getNumTelephone(), resultSet.getLocataire().getEmail(), resultSet.getLocataire().getLieuNaissance(), resultSet.getLocataire().getCivilite());
                        return new Location(bail, resultSet.getDateFinBail(), resultSet.getDateDernierLoyer(), resultSet.getPaiementAEffectuer(), locataire);
                    })
                    .collect(Collectors.toList());

            List<Location> filteredLocations;
            if (actifSwitch.isSelected()) {
                filteredLocations = allLocations.stream()
                        .filter(Location::getBailActifON)
                        .collect(Collectors.toList());
            } else {
                filteredLocations = allLocations.stream()
                        .filter(location -> !location.getBailActifON())
                        .collect(Collectors.toList());
            }
            locationTable.setItems(FXCollections.observableArrayList(filteredLocations));

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error loading locations", e);
        }
    }

}
