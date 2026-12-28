module ec.edu.epn.recetas {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens ec.edu.epn.recetas to javafx.fxml;
    opens ec.edu.epn.recetas.controladores to javafx.fxml;
    opens ec.edu.epn.recetas.modelos to javafx.base;
    exports ec.edu.epn.recetas;
    exports ec.edu.epn.recetas.controladores;
}