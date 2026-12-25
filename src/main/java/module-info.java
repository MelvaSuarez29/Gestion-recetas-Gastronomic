module ec.edu.epn.recetas {
    requires javafx.controls;
    requires javafx.fxml;


    opens ec.edu.epn.recetas to javafx.fxml;
    exports ec.edu.epn.recetas;
}