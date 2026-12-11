module cl.duoc.zona_sur {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;
    requires java.sql;

    opens cl.duoc.zona_sur to javafx.fxml;
    exports cl.duoc.zona_sur;
}