module ca.ucalgary.finalprojectgui {
    requires javafx.controls;
    requires javafx.fxml;
    requires junit;


    opens ca.ucalgary.finalprojectgui to javafx.fxml;
    exports ca.ucalgary.finalprojectgui;
}