module com.s.demo {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.naming;

    requires org.kordamp.bootstrapfx.core;
    requires java.sql;
    requires com.oracle.database.jdbc;
    requires java.desktop;

    opens vue to javafx.fxml;
    exports vue;
    exports utils;
    opens utils to javafx.fxml;
    exports controller;
    opens controller to javafx.fxml;
}