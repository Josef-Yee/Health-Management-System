package ca.ucalgary.finalprojectgui;

import javafx.fxml.FXML;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;

public class HelloController {

    @FXML private AnchorPane welcomePane;
    @FXML private HBox mainContentBox;

    @FXML private AnchorPane patientControls;
    @FXML private AnchorPane pharmacyControls;
    @FXML private AnchorPane doctorControls;
    @FXML private AnchorPane appointmentControls;
    @FXML private AnchorPane billingControls;

    @FXML private AnchorPane patientsPanel;
    @FXML private AnchorPane pharmacyPanel;
    @FXML private AnchorPane doctorsPanel;
    @FXML private AnchorPane appointmentsPanel;
    @FXML private AnchorPane billingPanel;


    private void showMainUI() {
        mainContentBox.setVisible(true);
    }

    private void showControlPanel(AnchorPane visiblePane) {
        patientControls.setVisible(false);
        pharmacyControls.setVisible(false);
        doctorControls.setVisible(false);
        appointmentControls.setVisible(false);
        billingControls.setVisible(false);
        visiblePane.setVisible(true);
    }

    private void showCentralPanel(AnchorPane visiblePane) {
        patientsPanel.setVisible(false);
        pharmacyPanel.setVisible(false);
        doctorsPanel.setVisible(false);
        appointmentsPanel.setVisible(false);
        billingPanel.setVisible(false);
        visiblePane.setVisible(true);
    }

    @FXML
    public void showPatientsPanel() {
        showMainUI();
        showControlPanel(patientControls);
        showCentralPanel(patientsPanel);
    }

    @FXML
    public void showPharmacyPanel() {
        showMainUI();
        showControlPanel(pharmacyControls);
        showCentralPanel(pharmacyPanel);
    }

    @FXML
    public void showDoctorsPanel() {
        showMainUI();
        showControlPanel(doctorControls);
        showCentralPanel(doctorsPanel);
    }

    @FXML
    public void showAppointmentsPanel() {
        showMainUI();
        showControlPanel(appointmentControls);
        showCentralPanel(appointmentsPanel);
    }

    @FXML
    public void showBillingPanel() {
        showMainUI();
        showControlPanel(billingControls);
        showCentralPanel(billingPanel);
    }
}
