module com.benediktas.demojavafxproject {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.benediktas.demojavafxproject to javafx.fxml;
    opens com.benediktas.demojavafxproject.controllers to javafx.fxml;
    exports com.benediktas.demojavafxproject;
    exports com.benediktas.demojavafxproject.controllers;


}