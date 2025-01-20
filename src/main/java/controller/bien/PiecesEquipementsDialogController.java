package controller.bien;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import modele.PieceEquipement;
import utils.SceneManager;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static utils.SceneManager.showErrorDialog;

public class PiecesEquipementsDialogController {

    @FXML
    private TextField pieceField;

    @FXML
    private TextField equipementField;

    @FXML
    private TableView<PieceEquipement> equipementsTable;

    private final Map<String, List<String>> piecesEquipementsMap = new HashMap<>();
    private final ObservableList<PieceEquipement> equipementsList = FXCollections.observableArrayList();

    private int maxPieces = 0; // Limite maximale des pièces

    @FXML
    public void initialize() {
        equipementsTable.setItems(equipementsList);
    }

    public void setMaxPieces(int maxPieces) {
        this.maxPieces = maxPieces;
    }

    @FXML
    private void ajouterEquipement() {
        String piece = pieceField.getText().trim();
        String equipement = equipementField.getText().trim();

        // Vérifier si les champs sont remplis
        if (piece.isEmpty() || equipement.isEmpty()) {
            SceneManager.showErrorDialog("Les champs 'Pièce' et 'Équipement' doivent être remplis.");
            return;
        }

        // Vérifier si le nombre de pièces uniques dépasse la limite
        if (!piecesEquipementsMap.containsKey(piece) && piecesEquipementsMap.size() >= maxPieces) {
            SceneManager.showErrorDialog("Vous avez atteint la limite maximale de pièces : " + maxPieces);
            return;
        }

        // Ajouter l'équipement à la pièce
        piecesEquipementsMap.putIfAbsent(piece, new ArrayList<>());
        piecesEquipementsMap.get(piece).add(equipement);

        // Ajouter à la liste observable pour affichage dans le tableau
        equipementsList.add(new PieceEquipement(piece, equipement));

        // Réinitialiser les champs
        pieceField.clear();
        equipementField.clear();
    }


    public Map<String, List<String>> getPiecesEquipementsMap() {
        return piecesEquipementsMap;
    }

    @FXML
    public void supprimerEquipement() {
        PieceEquipement selectedItem = equipementsTable.getSelectionModel().getSelectedItem();

        if (selectedItem != null) {
            equipementsList.remove(selectedItem);

            List<String> equipements = piecesEquipementsMap.get(selectedItem.getPiece());
            if (equipements != null) {
                equipements.remove(selectedItem.getEquipement());
                if (equipements.isEmpty()) {
                    piecesEquipementsMap.remove(selectedItem.getPiece());
                }
            }
        } else {
            showErrorDialog("Aucun équipement sélectionné pour suppression.");
        }
    }

    public void setEquipements(Map<String, List<String>> equipements) {
        piecesEquipementsMap.clear();
        equipementsList.clear();

        piecesEquipementsMap.putAll(equipements);

        // Ajouter les équipements existants à la liste observable pour le tableau
        equipements.forEach((piece, equipementsList) -> {
            equipementsList.forEach(equipement -> this.equipementsList.add(new PieceEquipement(piece, equipement)));
        });
    }

    private Runnable onEquipementChanged;

    public void setOnEquipementChanged(Runnable callback) {
        this.onEquipementChanged = callback;
    }

    private void notifyEquipementChanged() {
        if (onEquipementChanged != null) {
            onEquipementChanged.run();
        }
    }

    // Appelez notifyEquipementChanged() après chaque ajout ou suppression d'une pièce.
    public void removePiece(String piece) {
        piecesEquipementsMap.remove(piece); // Supprime la pièce
        notifyEquipementChanged();   // Notifie le changement
    }

}
