package modele.dao.requetes;

import modele.Locataire;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteUpdateLocataire extends Requete<Locataire> {
    @Override
    public String requete() {
        return "UPDATE SAE_Locataire SET Nom = ?, Prenom = ?, Adresse = ?, " +
                "CP = ?, Ville = ?, Telephone = ?, DateDeNaissance = ?, " +
                "Lieu_de_naissance = ?, Mail = ?, Civilite = ? " +
                "WHERE IDLocataire = ?";
    }

    @Override
    public void parametres(PreparedStatement prSt, Locataire locataire) {
        if (locataire == null) {
            throw new IllegalArgumentException("Le locataire ne peux être vide");
        }
        try {
            prSt.setString(1, locataire.getNom());
            prSt.setString(2, locataire.getPrenom());
            prSt.setString(3, locataire.getAdresse());
            prSt.setString(4, locataire.getCodePostal());
            prSt.setString(5, locataire.getVille());
            prSt.setString(6, locataire.getNumTelephone());
            prSt.setDate(7, Date.valueOf(locataire.getDateNaissance()));
            prSt.setString(8, locataire.getLieuNaissance());
            prSt.setString(9, locataire.getEmail());
            prSt.setString(10, locataire.getCivilite());
            prSt.setString(11, locataire.getIDLocataire());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
