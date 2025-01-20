module com.s.demo {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.naming;

    requires org.kordamp.bootstrapfx.core;
    requires java.sql;
    requires com.oracle.database.jdbc;
    requires java.desktop;
    requires org.controlsfx.controls;


    opens vue to javafx.fxml;
    exports vue;
    exports utils;
    opens utils to javafx.fxml;
    exports controller;
    opens controller to javafx.fxml;
    exports controller.bien;
    opens controller.bien to javafx.fxml;
    exports controller.batiment;
    opens controller.batiment to javafx.fxml;
    opens modele to javafx.base;
    exports modele;
    opens controller.location to javafx.fxml;
    exports controller.location;
    opens controller.locataire to javafx.fxml;
    exports controller.locataire;

}