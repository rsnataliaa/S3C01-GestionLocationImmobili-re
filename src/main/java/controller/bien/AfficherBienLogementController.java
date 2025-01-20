package controller.bien;

import controller.batiment.AfficherBatimentController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import modele.Bien;
import modele.Garage;
import modele.Logement;
import modele.dao.DaoBatiment;
import modele.dao.DaoBien;
import modele.dao.DaoGarage;
import modele.dao.DaoLogement;
import modele.dao.requetes.RequeteSelectBatimentById;
import modele.dao.requetes.RequeteSelectBienById;
import modele.dao.requetes.RequeteSelectGarageById;
import modele.dao.requetes.RequeteSelectLogementById;
import utils.SceneManager;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public class AfficherBienLogementController {
    private Logement logement; // Utilisation du champ déjà existant

    @FXML
    private TextField IDField;
    @FXML
    private TextField numFiscalField;
    @FXML
    private TextField surfaceField;
    @FXML
    private TextField complementField;
    @FXML
    private ComboBox<String> statutComboBox;
    @FXML
    private Spinner<Integer> nbPiecesSpinner;
    @FXML
    private Button afficherBienAssocieButton;
    private DaoLogement daoLogement;
    private DaoBatiment daoBatiment;
    private DaoGarage daoGarage;
    private DaoBien daoBien;

    public void initialize() {
        daoLogement = new DaoLogement();
        daoBatiment = new DaoBatiment();
        daoBien = new DaoBien();
        daoGarage = new DaoGarage();
        nbPiecesSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 100, 1));
        statutComboBox.getItems().addAll("Disponible", "Indisponible", "Loué", "EnRenovation");

    }

    private void updateMinPieces() {
        int nbPiecesExistantes = logement.getEquipements().size(); // Récupère le nombre actuel de pièces
        int currentValue = nbPiecesSpinner.getValue(); // Valeur actuelle du Spinner

        // Ajuste la valeur minimale du Spinner
        nbPiecesSpinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(nbPiecesExistantes, 100, currentValue)
        );

        // Si la valeur actuelle est inférieure au minimum, la corrige
        if (currentValue < nbPiecesExistantes) {
            nbPiecesSpinner.getValueFactory().setValue(nbPiecesExistantes);
        }
    }


    public void setLogement(Logement logement) {
        this.logement = logement;
        loadLogementData();

        // Met à jour le SpinnerValueFactory en fonction du logement
        if (logement != null) {
            nbPiecesSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(
                    logement.getNbPiece(), 100, logement.getNbPiece()
            ));
            if (logement.getIDBienAssocie() == null) {afficherBienAssocieButton.setDisable(true);}
        }
    }

    @FXML
    private void loadLogementData() {
        if (logement != null) {
            IDField.setText(logement.getIDBien());
            numFiscalField.setText(logement.getNumeroFiscal());
            surfaceField.setText(String.valueOf(logement.getSurface()));
            complementField.setText(logement.getComplementAdresse());
            statutComboBox.setValue(logement.getStatutBien());

            // Vérifiez que le ValueFactory n'est pas null avant de définir une valeur
            if (nbPiecesSpinner.getValueFactory() != null) {
                nbPiecesSpinner.getValueFactory().setValue(logement.getNbPiece());
            }
        }
    }

    @FXML
    private void openPiecesEquipementsDialog() {
        if (logement != null) { // Vérifiez que l'objet logement n'est pas null
            PiecesEquipementsDialogController controller = SceneManager.showDialog(
                    "Bien/Equipements.fxml",
                    "Modifier les Équipements",
                    dialogController -> {
                        System.out.println(logement.getNbPiece());
                        dialogController.setMaxPieces(logement.getNbPiece());
                        // Passez les équipements existants au contrôleur du dialogue
                        dialogController.setEquipements(logement.getEquipements());
                        int nbPiecesExistantes = logement.getEquipements().size();

                        nbPiecesSpinner.setValueFactory(
                                new SpinnerValueFactory.IntegerSpinnerValueFactory(nbPiecesExistantes, 100, nbPiecesSpinner.getValue())
                        );
                        dialogController.setOnEquipementChanged(this::updateMinPieces);
                    }
            );

            if (controller != null) {
                // Récupérez les équipements modifiés
                Map<String, List<String>> updatedEquipements = controller.getPiecesEquipementsMap();
                logement.setEquipements(updatedEquipements);
                updateMinPieces();

                // Mettez à jour le logement avec ses équipements
                try {
                    daoLogement.update(logement);
                } catch (SQLException e) {
                    e.printStackTrace();
                    // Gérer les erreurs
                }
            }
        }
    }

    @FXML
    public void modifierLogement(ActionEvent actionEvent) {
        try {
            // Vérifiez les champs et mettez à jour les informations du logement
            logement.setNumeroFiscal(numFiscalField.getText());
            logement.setSurface(Float.parseFloat(surfaceField.getText()));
            logement.setStatutBien(statutComboBox.getValue());
            logement.setComplementAdresse(complementField.getText());


            daoBien.update(logement.getBien());
            daoLogement.update(logement);

            // Retour à la liste
            SceneManager.switchScene("Bien/ListeBien.fxml");
        } catch (SQLException e) {
            e.printStackTrace();
            // Gérer les erreurs
        }
    }

    public void afficherBatiment(ActionEvent actionEvent) {
        SceneManager.switchScene("Batiment/AfficherBatiment.fxml", controller -> {
            if (controller instanceof AfficherBatimentController) {
                try {
                    ((AfficherBatimentController) controller).setBatiment(daoBatiment.findById(new RequeteSelectBatimentById(), logement.getBatiment().getIDBatiment()));
                } catch (SQLException e) {
                    SceneManager.switchScene("Le Batiment n'existe pas");
                }
            }
        });
    }

    @FXML
    public void afficherBienAssocie(ActionEvent actionEvent) {
        try {
            Logement logementAssoc = daoLogement.findById(new RequeteSelectLogementById(), logement.getIDBienAssocie());
            Garage garageAssoc = daoGarage.findById(new RequeteSelectGarageById(), logement.getIDBienAssocie());
            if (logementAssoc != null) {
                SceneManager.switchScene("Bien/AfficherBienLogement.fxml", controller -> {
                    if (controller instanceof AfficherBienLogementController) {
                        ((AfficherBienLogementController) controller).setLogement(logementAssoc);
                    }
                });
            } else if (garageAssoc != null) {
                System.out.println("openBienDetail1");
                System.out.println(garageAssoc.toString());
                SceneManager.switchScene("Bien/AfficherBienGarage.fxml", controller -> {
                    if (controller instanceof AfficherBienGarageController) {
                        ((AfficherBienGarageController) controller).setGarage(garageAssoc);
                    }
                });
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void supprimerLogement(ActionEvent actionEvent) {
        try {
            daoBien.delete(logement.getBien());
            daoLogement.delete(logement);
            SceneManager.switchScene("Bien/ListeBien.fxml");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
