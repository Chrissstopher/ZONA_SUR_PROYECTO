module cl.duoc.zona_sur {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;
    requires java.sql;
    requires jdk.compiler;

    opens cl.duoc.zona_sur to javafx.fxml;
    exports cl.duoc.zona_sur;

    opens cl.duoc.zona_sur.model to javafx.fxml;
    exports cl.duoc.zona_sur.model;

    opens cl.duoc.zona_sur.controller to javafx.fxml;
    exports cl.duoc.zona_sur.controller;


}