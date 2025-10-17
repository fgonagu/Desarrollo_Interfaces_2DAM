module com.example.calculadora {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires java.scripting;
    requires javafx.graphics;

    opens com.example.calculadora to javafx.fxml;
    exports com.example.calculadora;
}