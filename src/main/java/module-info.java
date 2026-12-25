module ec.edu.epn.recetas {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens ec.edu.epn.recetas to javafx.fxml;
    exports ec.edu.epn.recetas;
    exports ec.edu.epn.recetas.controladores;
    opens ec.edu.epn.recetas.controladores to javafx.fxml;
}