module ca.ucalgary.finalprojectgui {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.junit.jupiter.api;

    opens ca.ucalgary.finalprojectgui to javafx.fxml;
    exports ca.ucalgary.finalprojectgui;

    opens testing to org.junit.jupiter.api;
}
