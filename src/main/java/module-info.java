module grupo2.fxpruebas1 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    opens grupo2.fxpruebas1 to javafx.fxml;
    exports grupo2.fxpruebas1;
}
