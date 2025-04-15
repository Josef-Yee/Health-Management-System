package ca.ucalgary.finalprojectgui;

import Data.Billing;
import Data.Data;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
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
    @FXML private AnchorPane addBillingControls;
    @FXML private AnchorPane viewBillingControls;
    @FXML private AnchorPane removeBillingControls;

    @FXML private AnchorPane patientsPanel;
    @FXML private AnchorPane pharmacyPanel;
    @FXML private AnchorPane doctorsPanel;
    @FXML private AnchorPane appointmentsPanel;
    @FXML private AnchorPane billingPanel;

    @FXML private RadioButton billNotPaid;
    @FXML private RadioButton billPaid;
    @FXML private TextField addBillAmount;
    @FXML private TextField addBillID;
    @FXML private TextArea bottomTextArea;
    @FXML private Label statusLabel;
    @FXML private TextField idBIll;




    private void showMainUI() {
        mainContentBox.setVisible(true);
    }

    private void showControlPanel(AnchorPane visiblePane) {
        patientControls.setVisible(false);
        pharmacyControls.setVisible(false);
        doctorControls.setVisible(false);
        appointmentControls.setVisible(false);
        billingControls.setVisible(false);
        addBillingControls.setVisible(false);
        viewBillingControls.setVisible(false);
        removeBillingControls.setVisible(false);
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
    @FXML
    public void showAddBillingPanel() {
        showMainUI();
        showControlPanel(addBillingControls);
    }
    @FXML
    public void showViewBillsPanel() {
        showMainUI();
        showControlPanel(viewBillingControls);
    }
    @FXML
    public void showRemoveBillsPanel() {
        showMainUI();
        showControlPanel(removeBillingControls);
    }
    @FXML
    void billingBackButton(ActionEvent event) {
        showMainUI();
        showControlPanel(billingControls);
        showCentralPanel(billingPanel);
    }
    @FXML
    void addBill(ActionEvent event) {
        if (billPaid.isSelected()) {
            int id = Integer.parseInt(addBillID.getText());
            double amount = Double.parseDouble(addBillAmount.getText());
            Data.storeNewBill(id, amount, true);
            try {
                if (id < 0){
                    throw new NumberFormatException();
                }
            } catch (NumberFormatException e) {
                showMessage("Invalid Bill ID", false);
            }
            try {
                if (amount < 0){
                    throw new NumberFormatException();
                }
            } catch (NumberFormatException e) {
                showMessage("Bill amount cannot be negative.", false);
            }
            bottomTextArea.clear();
            bottomTextArea.appendText("Bill with Id: " + id + " has been added to the system! ");
            showMessage("Bill added succesfully.", true);
        }
        else if(billNotPaid.isSelected()) {
            int id = Integer.parseInt(addBillID.getText());
            double amount = Double.parseDouble(addBillAmount.getText());
            Data.storeNewBill(id, amount, false);
            bottomTextArea.clear();
            bottomTextArea.appendText("Bill with Id: " + id + " has been added to the system! ");
        }
    }
    @FXML
    void viewAllBills(ActionEvent event) {
        bottomTextArea.clear();
        if (Data.billsID.isEmpty()){
            bottomTextArea.appendText("There are currently no bills registered!");
        }
        else {
            bottomTextArea.appendText("Id\t\tcost\t\tPaid");
            for (Billing billing : Data.getAllBillings()) {
                bottomTextArea.appendText("\n" + billing.toString());
            }
        }
    }
    @FXML
    void viewIdBill(ActionEvent event) {
        int id = Integer.parseInt(idBIll.getText());
        bottomTextArea.clear();
        if (Data.billsID.get(id) == null){
            bottomTextArea.appendText("There are currently no bill registered with that ID. ");
        }
        else {
            bottomTextArea.appendText("Id\t\tcost\t\tPaid");
            bottomTextArea.appendText(Data.billsID.get(id).toString());
        }
    }
    private void showMessage(String message, boolean success) {
        statusLabel.setText(message);
        if (success) {
            statusLabel.setStyle("-fx-text-fill: green;");
        }
        else {
            statusLabel.setStyle("-fx-text-fill: red;");
        }
    }
    @FXML
    public void aboutPopup(ActionEvent actionEvent) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Hospital Management System");
        alert.setHeaderText("Message");
        alert.setContentText("Authors: Josef Yee, Anneth Maziku, Revathi Mudimela.\nEmails: josef.yee@ucalgary.ca, anneth.maziku@ucalgary.ca, revathi.mudimela@ucalgary.ca ");
        alert.show();
    }
    @FXML
    public void exitApp(ActionEvent actionEvent) {
        Platform.exit();
    }
}
