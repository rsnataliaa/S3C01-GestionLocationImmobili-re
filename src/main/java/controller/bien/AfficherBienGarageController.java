package controller.bien;

import controller.batiment.AfficherBatimentController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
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

public class AfficherBienGarageController {
    private Garage garage;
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
    private TextField accesField;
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
        statutComboBox.getItems().addAll("Disponible", "Indisponible", "Loué", "EnRenovation");
    }

    public void setGarage(Garage garage) {
        this.garage = garage;
        loadGarageData();
        if (garage != null) {
            try {
                if (daoBien.findById(new RequeteSelectBienById(), garage.getIDBienAssocie()) == null) {
                    afficherBienAssocieButton.setDisable(true);
                    garage.setIDBienAssocie(null);
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }

    private void loadGarageData() {
        if (garage != null) {
            IDField.setText(garage.getIDBien());
            numFiscalField.setText(garage.getNumeroFiscal());
            surfaceField.setText(String.valueOf(garage.getSurface()));
            complementField.setText(garage.getComplementAdresse());
            statutComboBox.setValue(garage.getStatutBien());
            accesField.setText(garage.getAcces());
        }

    }

    @FXML
    public void afficherBienAssocie(ActionEvent actionEvent) {
        try {
            Logement logementAssoc = daoLogement.findById(new RequeteSelectLogementById(), garage.getIDBienAssocie());
            Garage garageAssoc = daoGarage.findById(new RequeteSelectGarageById(), garage.getIDBienAssocie());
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



    public void afficherBatiment(ActionEvent actionEvent) {
        SceneManager.switchScene("Batiment/AfficherBatiment.fxml", controller -> {
            if (controller instanceof AfficherBatimentController) {
                try {
                    ((AfficherBatimentController) controller).setBatiment(daoBatiment.findById(new RequeteSelectBatimentById(), garage.getBatiment().getIDBatiment()));
                } catch (SQLException e) {
                    SceneManager.switchScene("Le Batiment n'existe pas");
                }
            }
        });
    }

    public void modifierGarage(ActionEvent actionEvent) {
        try {
            // Vérifiez les champs et mettez à jour les informations du logement
            garage.setNumeroFiscal(numFiscalField.getText());
            garage.setSurface(Float.parseFloat(surfaceField.getText()));
            garage.setStatutBien(statutComboBox.getValue());
            garage.setComplementAdresse(complementField.getText());


            daoBien.update(garage.getBien());
            daoGarage.update(garage);

            // Retour à la liste
            SceneManager.switchScene("Bien/ListeBien.fxml");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void supprimerGarage(ActionEvent actionEvent) {
        try {
            daoBien.delete(garage.getBien());
            daoGarage.delete(garage);
            SceneManager.switchScene("Bien/ListeBien.fxml");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
