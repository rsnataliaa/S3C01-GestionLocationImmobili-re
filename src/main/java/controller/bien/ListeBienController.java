package controller.bien;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import modele.*;
import modele.dao.DaoBatiment;
import modele.dao.DaoBien;
import modele.dao.DaoGarage;
import modele.dao.DaoLogement;
import modele.dao.requetes.RequeteSelectBatimentById;
import modele.dao.requetes.RequeteSelectBienById;
import modele.dao.requetes.RequeteSelectGarageById;
import modele.dao.requetes.RequeteSelectLogementById;
import org.controlsfx.control.ToggleSwitch;
import utils.SceneManager;

import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

public class ListeBienController {
    @FXML
    private TableView<LogementTableViewData> logementTableView;
    @FXML
    private TableColumn<LogementTableViewData, String> idColumn;
    @FXML
    private TableColumn<LogementTableViewData, String> numeroFiscalColumn;
    @FXML
    private TableColumn<LogementTableViewData, Float> surfaceColumn;
    @FXML
    private TableColumn<LogementTableViewData, String> statutColumn;
    @FXML
    private TableColumn<LogementTableViewData, String> adresseColumn;
    @FXML
    private TableColumn<LogementTableViewData, String> villeColumn;
    @FXML
    private TableColumn<LogementTableViewData, String> codePostalColumn;
    @FXML
    private TableColumn<LogementTableViewData, String> complementAdresseColumn;
    @FXML
    private TableColumn<LogementTableViewData, String> idBienAssocieColumn;
    @FXML
    private TableColumn<LogementTableViewData, ?> nbPieceOrAccesColumn;
    @FXML
    private ToggleSwitch typeSwitch;

    private final DaoBatiment daoBatiment;
    private final DaoBien daoBien;
    private final DaoLogement daoLogement;
    private final DaoGarage daoGarage;

    public ListeBienController() {
        daoBien = new DaoBien();
        daoBatiment = new DaoBatiment();
        daoLogement = new DaoLogement();
        daoGarage = new DaoGarage();
    }

    @FXML
    public void initialize() {
        // Associer les colonnes aux propriétés
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        numeroFiscalColumn.setCellValueFactory(new PropertyValueFactory<>("numeroFiscal"));
        surfaceColumn.setCellValueFactory(new PropertyValueFactory<>("surface"));
        statutColumn.setCellValueFactory(new PropertyValueFactory<>("statut"));
        adresseColumn.setCellValueFactory(new PropertyValueFactory<>("adresse"));
        villeColumn.setCellValueFactory(new PropertyValueFactory<>("ville"));
        codePostalColumn.setCellValueFactory(new PropertyValueFactory<>("codePostal"));
        complementAdresseColumn.setCellValueFactory(new PropertyValueFactory<>("complementAdresse"));
        idBienAssocieColumn.setCellValueFactory(new PropertyValueFactory<>("idBienAssocie"));

        try {
            nbPieceOrAccesColumn.setText("Nb Pièces");
            nbPieceOrAccesColumn.setCellValueFactory(new PropertyValueFactory<>("nbPiece"));
            loadLogements();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        typeSwitch.selectedProperty().addListener((observable, oldValue, newValue) -> {
            try {
                if (newValue) {
                    nbPieceOrAccesColumn.setText("Nb Pièces");
                    nbPieceOrAccesColumn.setCellValueFactory(new PropertyValueFactory<>("nbPiece"));
                    loadLogements();
                } else {
                    nbPieceOrAccesColumn.setText("Accès");
                    nbPieceOrAccesColumn.setCellValueFactory(new PropertyValueFactory<>("acces"));
                    loadGarages();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        });

        // Gérer le double-clic sur une ligne
        logementTableView.setOnMouseClicked(this::handleRowDoubleClick);
    }

    private void loadLogements() throws SQLException {
        List<Logement> logements = daoLogement.findAll();
        System.out.println(logements);
        ObservableList<LogementTableViewData> tableData = FXCollections.observableArrayList();

        for (Logement logement : logements) {
            Bien bien = daoBien.findById(new RequeteSelectBienById(), logement.getIDBien());
            Batiment batiment = daoBatiment.findById(new RequeteSelectBatimentById(), bien.getBatiment().getIDBatiment());

            LogementTableViewData rowData = new LogementTableViewData(
                    logement.getIDBien(),
                    logement.getNumeroFiscal(),
                    logement.getSurface(),
                    logement.getStatutBien(),
                    batiment.getAdresse(),
                    batiment.getVille(),
                    batiment.getCodePostal(),
                    logement.getComplementAdresse(),
                    logement.getIDBienAssocie(),
                    logement.getNbPiece(),
                    null // Pas d'accès pour les logements
            );

            tableData.add(rowData);
        }

        logementTableView.setItems(tableData);
    }

    private void loadGarages() throws SQLException {
        List<Garage> garages = daoGarage.findAll();
        ObservableList<LogementTableViewData> tableData = FXCollections.observableArrayList();

        for (Garage garage : garages) {
            Bien bien = daoBien.findById(new RequeteSelectBienById(), garage.getIDBien());
            Batiment batiment = daoBatiment.findById(new RequeteSelectBatimentById(), bien.getBatiment().getIDBatiment());

            LogementTableViewData rowData = new LogementTableViewData(
                    garage.getIDBien(),
                    garage.getNumeroFiscal(),
                    garage.getSurface(),
                    garage.getStatutBien(),
                    batiment.getAdresse(),
                    batiment.getVille(),
                    batiment.getCodePostal(),
                    garage.getComplementAdresse(),
                    garage.getIDBienAssocie(),
                    null, // Pas de nombre de pièces pour les garages
                    garage.getAcces()
            );

            tableData.add(rowData);
        }

        logementTableView.setItems(tableData);
    }

    private void handleRowDoubleClick(MouseEvent event) {
        if (event.getClickCount() == 2) {
            System.out.println("handleRowDoubleClick");
            LogementTableViewData selectedData = logementTableView.getSelectionModel().getSelectedItem();
            if (selectedData != null) {
                openBienDetail(selectedData);
            }
        }
    }

    private void openBienDetail(LogementTableViewData data) {
        try {
            if (data != null) {
                Logement logement = daoLogement.findById(new RequeteSelectLogementById(), data.getId());
                Garage garage = daoGarage.findById(new RequeteSelectGarageById(), data.getId());
                if (logement != null) {
                    System.out.println("openBienDetail");
                    System.out.println(logement);
                    SceneManager.switchScene("Bien/AfficherBienLogement.fxml", controller -> {
                        if (controller instanceof AfficherBienLogementController) {
                            ((AfficherBienLogementController) controller).setLogement(logement);
                        }
                    });
                } else {
                    System.out.println("openBienDetail1");
                    System.out.println(garage.toString());
                    SceneManager.switchScene("Bien/AfficherBienGarage.fxml", controller -> {
                        if (controller instanceof AfficherBienGarageController) {
                            ((AfficherBienGarageController) controller).setGarage(garage);
                        }
                    });
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void openAjouterLogement(ActionEvent actionEvent) {
        SceneManager.switchScene("Bien/AjouterBienLogement.fxml");
    }
}
