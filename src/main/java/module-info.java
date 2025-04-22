module ca.ucalgary.finalprojectgui {
    requires javafx.controls;
    requires javafx.fxml;

    opens ca.ucalgary.finalprojectgui to javafx.fxml, org.junit.jupiter.api;
    exports ca.ucalgary.finalprojectgui;
}
