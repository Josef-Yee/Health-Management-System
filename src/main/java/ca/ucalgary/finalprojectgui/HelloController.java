package ca.ucalgary.finalprojectgui;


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
    @FXML private AnchorPane StaffControls;
    @FXML private AnchorPane billingControls;
    @FXML private AnchorPane addBillingControls;
    @FXML private AnchorPane viewBillingControls;
    @FXML private AnchorPane removeBillingControls;

    @FXML private AnchorPane patientsPanel;
    @FXML private AnchorPane pharmacyPanel;
    @FXML private AnchorPane doctorsPanel;
    @FXML private AnchorPane appointmentsPanel;
    @FXML private AnchorPane billingPanel;
    @FXML private AnchorPane staffPanel;

    @FXML private RadioButton billNotPaid;
    @FXML private RadioButton billPaid;
    @FXML private TextField addBillAmount;
    @FXML private TextField addBillID;
    @FXML private TextArea bottomTextArea;
    @FXML private Label statusLabel;

    @FXML private TextField doctorIdField;
    @FXML private TextField doctorNameField;
    @FXML private TextField doctorSpecializationField;

    @FXML private TextField staffIdField;
    @FXML private TextField staffNameField;
    @FXML private TextField staffRoleField;




    private void showMainUI() {
        mainContentBox.setVisible(true);
    }

    private void showControlPanel(AnchorPane visiblePane) {
        patientControls.setVisible(false);
        pharmacyControls.setVisible(false);
        doctorControls.setVisible(false);
        appointmentControls.setVisible(false);
        billingControls.setVisible(false);
        StaffControls.setVisible(false);
        visiblePane.setVisible(true);
    }

    private void showCentralPanel(AnchorPane visiblePane) {
        patientsPanel.setVisible(false);
        pharmacyPanel.setVisible(false);
        doctorsPanel.setVisible(false);
        appointmentsPanel.setVisible(false);
        billingPanel.setVisible(false);
        staffPanel.setVisible(false);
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
    public void showHospitalStaffPanel(){
        showMainUI();
        showControlPanel(StaffControls);
        showCentralPanel(staffPanel);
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
            Data.Data.storeNewBill(id, amount, true);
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
            Data.Data.storeNewBill(id, amount, false);
            bottomTextArea.clear();
            bottomTextArea.appendText("Bill with Id: " + id + " has been added to the system! ");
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


    @FXML
    private void handleClearStaffFields() {
        staffIdField.clear();
        staffNameField.clear();
        staffRoleField.clear();
        bottomTextArea.clear();
    }
    @FXML
    private void handleAddStaff() {
        String name = staffNameField.getText();
        String role = staffRoleField.getText();

        if (name.isEmpty() || role.isEmpty()) {
            statusLabel.setText("Please enter both name and role.");
            return;
        }
        int id = Data.Data.staffIdCounter++;
        Data.Staff newStaff = new Data.Staff(name, role, id);
        Data.Data.storeStaff(newStaff);

        statusLabel.setText("Staff added with ID: " + id);

        bottomTextArea.setText(
                "New Staff Member Added:\n" +
                        "ID: " + id + "\n" +
                        "Name: " + name + "\n" +
                        "Role: " + role
        );

        handleClearStaffFields();
    }
    @FXML
    private void handleViewAllStaff() {
        if (Data.Data.staffMap.isEmpty()) {
            bottomTextArea.setText("No staff in system.");
            return;
        }

        StringBuilder sb = new StringBuilder("All Staff:\n\n");
        for (Data.Staff s : Data.Data.staffMap.values()) {
            sb.append("ID: ").append(s.getId())
                    .append(" | Name: ").append(s.getName())
                    .append(" | Role: ").append(s.getRole())
                    .append("\n");
        }

        bottomTextArea.setText(sb.toString());
    }
    @FXML
    private void handleRemoveStaff() {
        try {
            int id = Integer.parseInt(staffIdField.getText());
            Data.Staff removed = Data.Data.staffMap.remove(id);

            if (removed != null) {
                bottomTextArea.setText("Removed staff:\n" + removed.toString());
                statusLabel.setText(" Staff removed.");
                handleClearStaffFields();
            } else {
                statusLabel.setText(" No staff found with ID: " + id);
            }
        } catch (NumberFormatException e) {
            statusLabel.setText("Invalid ID.");
        }
    }
    @FXML
    private void handleLoadStaffById() {
        try {
            int id = Integer.parseInt(staffIdField.getText());
            Data.Staff s = Data.Data.staffMap.get(id);

            if (s != null) {
                staffNameField.setText(s.getName());
                staffRoleField.setText(s.getRole());
                bottomTextArea.setText("Staff loaded:\n" + s.toString());
                statusLabel.setText("Staff loaded.");
            } else {
                statusLabel.setText("No staff with ID: " + id);
            }
        } catch (NumberFormatException e) {
            statusLabel.setText("Invalid ID format.");
        }

    }


    @FXML
    private void handleClearDoctorFields() {
        doctorIdField.clear();
        doctorNameField.clear();
        doctorSpecializationField.clear();
        bottomTextArea.clear();
    }
    @FXML
    private void handleAddDoctor() {
        try {
            int id = Integer.parseInt(doctorIdField.getText());

            Data.Staff staff = Data.Data.staffMap.get(id);
            if (staff == null || !staff.getRole().equalsIgnoreCase("Doctor")) {
                statusLabel.setText("Staff ID not found or not a doctor.");
                return;
            }

            if (Data.Data.doctorMap.containsKey(id)) {
                statusLabel.setText("Doctor already exists with ID: " + id);
                return;
            }

            doctorNameField.setText(staff.getName());
            String specialization = doctorSpecializationField.getText();
            Data.Doctor doctor = new Data.Doctor(staff, specialization);
            Data.Data.storeDoctor(doctor);

            statusLabel.setText("Doctor added with ID: " + id);
            bottomTextArea.setText("New doctor:\n" + doctor);


        } catch (NumberFormatException e) {
            statusLabel.setText(" Invalid ID format.");
        }
    }
    @FXML
    private void handleRemoveDoctor() {
        try {
            int id = Integer.parseInt(doctorIdField.getText());
            Data.Doctor removed = Data.Data.doctorMap.remove(id);


            if (removed != null) {
                bottomTextArea.setText("Doctor removed:\n" + removed);
                statusLabel.setStyle("-fx-text-fill: green;");
                statusLabel.setText("Doctor removed.");
                handleClearDoctorFields();
            } else {
                statusLabel.setStyle("-fx-text-fill: red;");
                statusLabel.setText(" Doctor not found with ID: " + id);
            }
        } catch (NumberFormatException e) {
            statusLabel.setText(" Invalid ID.");
        }
    }
    @FXML
    private void handleViewAllDoctors() {
        var all = Data.Data.getAllDoctors();

        if (all.isEmpty()) {
            bottomTextArea.setText("No doctors in system.");
            return;
        }

        StringBuilder sb = new StringBuilder("Doctors:\n\n");
        for (Data.Doctor d : all) {
            sb.append(d.toString()).append("\n");
        }
        bottomTextArea.setText(sb.toString());
    }
    @FXML
    private void handleUpdateDoctor() {
        try {
            int id = Integer.parseInt(doctorIdField.getText());
            Data.Doctor oldDoctor = Data.Data.getDoctor(id);

            if (oldDoctor == null) {
                statusLabel.setText("Doctor not found.");
                return;
            }

            doctorNameField.setText(oldDoctor.getName());

            String specialization = doctorSpecializationField.getText();
            Data.Doctor updated = new Data.Doctor(Data.Data.staffMap.get(id), specialization);
            Data.Data.storeDoctor(updated);

            bottomTextArea.setText("Doctor updated:\n" + updated);
            statusLabel.setStyle("-fx-text-fill: green;");
            statusLabel.setText("Doctor specialization updated.");

        } catch (Exception e) {
            statusLabel.setStyle("-fx-text-fill: red;");
            statusLabel.setText("Error: " + e.getMessage());
        }
    }
    @FXML
    private void handleLoadDoctorById() {
        try {
            int id = Integer.parseInt(doctorIdField.getText());
            Data.Doctor doc = Data.Data.getDoctor(id);

            if (doc != null) {
                doctorNameField.setText(doc.getName());
                doctorSpecializationField.setText(doc.getSpecialization());
                bottomTextArea.setText("Doctor loaded:\n" + doc);
                statusLabel.setText("Doctor loaded.");
            } else {
                statusLabel.setStyle("-fx-text-fill: green;");
                statusLabel.setText("Doctor not found with ID: " + id);
            }
        } catch (NumberFormatException e) {
            statusLabel.setStyle("-fx-text-fill: red;");
            statusLabel.setText("Invalid ID.");
        }
    }
}
