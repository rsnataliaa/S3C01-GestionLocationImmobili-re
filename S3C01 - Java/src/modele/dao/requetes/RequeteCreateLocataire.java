package modele.dao.requetes;

import modele.Locataire;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RequeteCreateLocataire extends Requete<modele.Locataire> {
    @Override
    public String requete() {
        return "INSERT INTO SAE_Locataire (IDLocataire, Nom, Prenom, Adresse, CP, Ville, Telephone, DateDeNaissance, " +
                "   Lieu_de_naissance, Mail, Civilite) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
    }

    @Override
    public void parametres(PreparedStatement prSt, Locataire locataire) {
        if (locataire == null) {
            throw new IllegalArgumentException("Le locataire ne peux être vide");
        }
        try {
            prSt.setString(1, locataire.getIDLocataire());
            prSt.setString(2, locataire.getNom());
            prSt.setString(3, locataire.getPrenom());
            prSt.setString(4, locataire.getAdresse());
            prSt.setString(5, locataire.getCodePostal());
            prSt.setString(6, locataire.getVille());
            prSt.setString(7, locataire.getNumTelephone());
            prSt.setDate(8, Date.valueOf(locataire.getDateNaissance()));
            prSt.setString(9, locataire.getLieuNaissance());
            prSt.setString(10, locataire.getEmail());
            prSt.setString(11, locataire.getCivilite());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
