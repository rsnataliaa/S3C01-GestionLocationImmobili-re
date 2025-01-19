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
    opens utils to javafx.fxml;
    exports utils;
    opens controller to javafx.fxml;
    exports controller;
    opens controller.bien to javafx.fxml;
    exports controller.bien;
    opens controller.batiment to javafx.fxml;
    exports controller.batiment;
    opens controller.location to javafx.fxml;
    exports controller.location;
    opens modele to javafx.base;
    exports modele;

}