module org.bfa.registrocalificacion {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.bfa.registrocalificacion to javafx.fxml;
    exports org.bfa.registrocalificacion;
}