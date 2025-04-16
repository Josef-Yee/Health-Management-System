package ca.ucalgary.finalprojectgui;

import Data.Billing;
import Data.Staff;
import Data.Data;
import Data.Doctor;
import Data.Appointment;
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
    @FXML private AnchorPane addAppointmentControls;
    @FXML private AnchorPane viewAppointmentControls;
    @FXML private AnchorPane cancelAppointmentControls;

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
    @FXML private TextField idBIll;
    @FXML private TextField removeIdBill;

    @FXML private TextField addAppointmentName;
    @FXML private TextField addDoctorId;
    @FXML private TextField addDateandTime;
    @FXML private TextField removeAppointmentId;
    @FXML private TextField viewAppointmentId;

    @FXML private TextField doctorIdField;
    @FXML private TextField doctorNameField;
    @FXML private TextField doctorSpecializationField;

    @FXML private TextField appointmentIdField;
    @FXML private TextField appointmentDoctorIdField;
    @FXML private TextField appointmentPatientNameField;
    @FXML private TextField appointmentDateTimeField;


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
        addBillingControls.setVisible(false);
        viewBillingControls.setVisible(false);
        removeBillingControls.setVisible(false);
        addAppointmentControls.setVisible(false);
        viewAppointmentControls.setVisible(false);
        cancelAppointmentControls.setVisible(false);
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
    public void showAddAppointmentsPanel() {
        showMainUI();
        showControlPanel(addAppointmentControls);
    }
    @FXML
    public void showViewAppointmentsPanel() {
        showMainUI();
        showControlPanel(viewAppointmentControls);
    }
    @FXML
    public void showCancelAppointmentsPanel() {
        showMainUI();
        showControlPanel(cancelAppointmentControls);
    }
    @FXML
    void appointmentBackButton(ActionEvent event) {
        showMainUI();
        showControlPanel(appointmentControls);
        showCentralPanel(appointmentsPanel);
    }
    @FXML
    void billingBackButton(ActionEvent event) {
        showMainUI();
        showControlPanel(billingControls);
        showCentralPanel(billingPanel);
    }
    @FXML
    void addAppointment(ActionEvent event) {
        try {
            String name = addAppointmentName.getText();
            int doctorID = Integer.parseInt(addDoctorId.getText());
            String dateAndTime = addDateandTime.getText();
// Check doctor exists
            if (!Data.doctorMap.containsKey(doctorID)) {
                showMessage("Doctor ID not found.", false );
            }
// Check for time conflict
            for (Appointment appointment : Data.getAllAppointments()) {
                if (appointment.getDoctorId() == doctorID && appointment.getDateTime().equalsIgnoreCase(dateAndTime)) {
                    bottomTextArea.appendText("This doctor already has an appointment at this time.");
                }
            }
            Appointment appointment = new Appointment(Data.appointmentIdCounter, doctorID, name, dateAndTime);
            Data.storeAppointment(appointment);
            bottomTextArea.clear();
            bottomTextArea.appendText("Appointment booked with ID: " + Data.appointmentIdCounter++);
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }
    @FXML
    void viewAllAppointments(ActionEvent event) {
        bottomTextArea.clear();
        if (Data.getAllAppointments().isEmpty()) {
            bottomTextArea.clear();
            bottomTextArea.appendText("No appointments found.");
        }
        for (Appointment appointment : Data.getAllAppointments()) {
            bottomTextArea.appendText(appointment.toString());
        }
    }

    @FXML
    void viewAppointment(ActionEvent event) {
        try {
            int id = Integer.parseInt(viewAppointmentId.getText());
            Appointment appointment = Data.getAppointment(id); // assumes you have this method
            if (appointment != null) {
                bottomTextArea.clear();
                bottomTextArea.appendText(appointment.toString());
            } else {
                bottomTextArea.clear();
                bottomTextArea.appendText("Appointment with ID " + id + " not found.");
            }
        }catch(NumberFormatException e) {
            showMessage("Please enter a valid ID.", false );
        }
    }
    @FXML
    void removeAppointment(ActionEvent event) {
        try {
            int id = Integer.parseInt(removeAppointmentId.getText());
            if (Data.removeAppointment(id)) {
                bottomTextArea.clear();
                bottomTextArea.appendText("Appointment ID " + id + " removed.");
            } else {
                bottomTextArea.clear();
                bottomTextArea.appendText("Appointment ID " + id + " not found.");
            }
        }catch (NumberFormatException e) {
            showMessage("Invalid Input", false);
        }
    }
    @FXML
    void addBill(ActionEvent event) {
        if (billPaid.isSelected()) {
            try {
                int id = Integer.parseInt(addBillID.getText());
                double amount = Double.parseDouble(addBillAmount.getText());
                Data.storeNewBill(id, amount, true);
                try {
                    if (id < 0) {
                        throw new NumberFormatException();
                    }
                } catch (NumberFormatException e) {
                    showMessage("Invalid Bill ID", false);
                }
                try {
                    if (amount < 0) {
                        throw new NumberFormatException();
                    }
                } catch (NumberFormatException e) {
                    showMessage("Bill amount cannot be negative.", false);
                }
                bottomTextArea.clear();
                bottomTextArea.appendText("Bill with Id: " + id + " has been added to the system! ");
                showMessage("Bill added succesfully.", true);
            }catch (NumberFormatException e) {
                showMessage("Invalid Input", false);
            }
        }
        else if(billNotPaid.isSelected()) {
            try {
                int id = Integer.parseInt(addBillID.getText());
                double amount = Double.parseDouble(addBillAmount.getText());
                Data.storeNewBill(id, amount, false);
                bottomTextArea.clear();
                bottomTextArea.appendText("Bill with Id: " + id + " has been added to the system! ");
            }catch (NumberFormatException e) {
                showMessage("Invalid Input", false);
            }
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
        try {
            int id = Integer.parseInt(idBIll.getText());
            bottomTextArea.clear();
            if (Data.billsID.get(id) == null) {
                bottomTextArea.appendText("There are currently no bill registered with that ID. ");
            } else {
                bottomTextArea.appendText("Id\t\tcost\t\tPaid");
                bottomTextArea.appendText(Data.billsID.get(id).toString());
            }
        }catch (NumberFormatException e) {
            showMessage("Invalid Input", false);
        }
    }
    @FXML
    void removeBill(ActionEvent event) {
        bottomTextArea.clear();
        try {
            int id = Integer.parseInt(removeIdBill.getText());
            if (removeIdBill.getText().isEmpty()) {
                showMessage("Please Enter a valid Bill ID.", false);
            }
            if (Data.billsID.remove(id) != null) {
                bottomTextArea.appendText("Bill " + id + " has been removed from the system!");
            } else {
                bottomTextArea.appendText("Bill not found.");
            }
        }catch (NumberFormatException e) {
            showMessage("Invalid Bill ID", false);
        }
    }
    private void showMessage(String message, boolean success) {
        statusLabel.setText("");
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
            statusLabel.setStyle("-fx-text-fill: red;");
            statusLabel.setText("Please enter both name and role.");
            return;
        }
        int id = Data.staffIdCounter++;
        Staff newStaff = new Staff(name, role, id);
        Data.storeStaff(newStaff);

        statusLabel.setStyle("-fx-text-fill: green;");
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
        if (Data.staffMap.isEmpty()) {
            statusLabel.setStyle("-fx-text-fill: black;");
            bottomTextArea.setText("No staff in system.");
            statusLabel.setText("Viewing all Staff members.");
            return;
        }

        StringBuilder sb = new StringBuilder("All Staff:\n\n");
        for (Staff s : Data.staffMap.values()) {
            sb.append("ID: ").append(s.getId())
                    .append(" | Name: ").append(s.getName())
                    .append(" | Role: ").append(s.getRole())
                    .append("\n");
        }

        statusLabel.setStyle("-fx-text-fill: black;");
        statusLabel.setText("Viewing all Staff members.");
        bottomTextArea.setText(sb.toString());
    }
    @FXML
    private void handleRemoveStaff() {
        try {
            int id = Integer.parseInt(staffIdField.getText());
            Staff removed = Data.staffMap.remove(id);

            if (removed != null) {
                bottomTextArea.setText("Removed staff:\n" + removed.toString());
                statusLabel.setStyle("-fx-text-fill: green;");
                statusLabel.setText(" Staff removed.");
                handleClearStaffFields();
            } else {
                statusLabel.setStyle("-fx-text-fill: red;");
                statusLabel.setText(" No staff found with ID: " + id);
            }
        } catch (NumberFormatException e) {
            statusLabel.setStyle("-fx-text-fill: red;");
            statusLabel.setText("Invalid ID.");
        }
    }
    @FXML
    private void handleLoadStaffById() {
        try {
            int id = Integer.parseInt(staffIdField.getText());
            Staff s = Data.staffMap.get(id);

            if (s != null) {
                staffNameField.setText(s.getName());
                staffRoleField.setText(s.getRole());
                bottomTextArea.setText("Staff loaded:\n" + s);
                statusLabel.setStyle("-fx-text-fill: green;");
                statusLabel.setText("Staff loaded.");
            } else {
                statusLabel.setStyle("-fx-text-fill: red;");
                statusLabel.setText("No staff with ID: " + id);
            }
        } catch (NumberFormatException e) {
            statusLabel.setStyle("-fx-text-fill: red;");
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

            Staff staff = Data.staffMap.get(id);
            if (staff == null || !staff.getRole().equalsIgnoreCase("Doctor")) {
                statusLabel.setStyle("-fx-text-fill: red;");
                statusLabel.setText("Staff ID not found or not a doctor.");
                return;
            }

            if (Data.doctorMap.containsKey(id)) {
                statusLabel.setStyle("-fx-text-fill: red;");
                statusLabel.setText("Doctor already exists with ID: " + id);
                return;
            }

            doctorNameField.setText(staff.getName());
            String specialization = doctorSpecializationField.getText();
            Doctor doctor = new Doctor(staff, specialization);
            Data.storeDoctor(doctor);

            statusLabel.setStyle("-fx-text-fill: green;");
            statusLabel.setText("Doctor added with ID: " + id);
            bottomTextArea.setText("New doctor:\n" + doctor);


        } catch (NumberFormatException e) {
            statusLabel.setStyle("-fx-text-fill: red;");
            statusLabel.setText(" Invalid ID format.");
        }
    }
    @FXML
    private void handleRemoveDoctor() {
        try {
            int id = Integer.parseInt(doctorIdField.getText());
            Doctor removed = Data.doctorMap.remove(id);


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
            statusLabel.setStyle("-fx-text-fill: red;");
            statusLabel.setText(" Invalid ID.");
        }
    }
    @FXML
    private void handleViewAllDoctors() {
        var all = Data.getAllDoctors();

        if (all.isEmpty()) {
            statusLabel.setStyle("-fx-text-fill: black;");
            bottomTextArea.setText("No doctors in system.");
            statusLabel.setText("Viewing all doctors");
            return;
        }

        StringBuilder sb = new StringBuilder("Doctors:\n\n");
        for (Doctor d : all) {
            sb.append(d.toString()).append("\n");
        }
        bottomTextArea.setText(sb.toString());
        statusLabel.setStyle("-fx-text-fill: black;");
        statusLabel.setText("Viewing all doctors");
    }
    @FXML
    private void handleUpdateDoctor() {
        try {
            int id = Integer.parseInt(doctorIdField.getText());
            Doctor oldDoctor = Data.getDoctor(id);

            if (oldDoctor == null) {
                statusLabel.setText("Doctor not found.");
                return;
            }

            doctorNameField.setText(oldDoctor.getName());

            String specialization = doctorSpecializationField.getText();
            Doctor updated = new Doctor(Data.staffMap.get(id), specialization);
            Data.storeDoctor(updated);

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
            Doctor doc = Data.getDoctor(id);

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

    @FXML
    private void handleClearAppointmentFields() {
        appointmentIdField.clear();
        appointmentDoctorIdField.clear();
        appointmentPatientNameField.clear();
        appointmentDateTimeField.clear();
        bottomTextArea.clear();
    }
    @FXML
    private void handleAddAppointment() {
        try {
            int doctorId = Integer.parseInt(appointmentDoctorIdField.getText());
            String patientName = appointmentPatientNameField.getText();
            String dateTime = appointmentDateTimeField.getText();

            int id = Data.appointmentIdCounter++;
            Appointment appointment = new Appointment(id, doctorId, patientName, dateTime);
            Data.storeAppointment(appointment);

            statusLabel.setText("Appointment added with ID: " + id);
            statusLabel.setStyle("-fx-text-fill: green;");
            bottomTextArea.setText("New Appointment:\n" + appointment);

            handleClearAppointmentFields();

        } catch (Exception e) {
            statusLabel.setText("Failed to add appointment.");
            statusLabel.setStyle("-fx-text-fill: red;");
        }
    }
    @FXML
    private void handleRemoveAppointment() {
        try {
            int id = Integer.parseInt(appointmentIdField.getText());
            if (Data.removeAppointment(id)) {
                statusLabel.setText("Appointment removed.");
                statusLabel.setStyle("-fx-text-fill: green;");
                bottomTextArea.setText("Removed appointment with ID: " + id);
                handleClearAppointmentFields();
            } else {
                statusLabel.setText("Appointment not found.");
                statusLabel.setStyle("-fx-text-fill: red;");
            }
        } catch (NumberFormatException e) {
            statusLabel.setText("Invalid appointment ID.");
            statusLabel.setStyle("-fx-text-fill: red;");
        }
    }
    @FXML
    private void handleViewAllAppointments() {
        var all = Data.getAllAppointments();

        if (all.isEmpty()) {
            statusLabel.setStyle("-fx-text-fill: black;");
            bottomTextArea.setText("No appointments in system.");
            statusLabel.setText("No appointments to show.");
            return;
        }

        StringBuilder sb = new StringBuilder("Appointments:\n\n");
        for (Appointment a : all) {
            sb.append(a.toString()).append("\n");
        }

        bottomTextArea.setText(sb.toString());
        statusLabel.setStyle("-fx-text-fill: black;");
        statusLabel.setText("Viewing all appointments.");
    }
    @FXML
    private void handleLoadAppointmentById() {
        try {
            int id = Integer.parseInt(appointmentIdField.getText());
            Appointment a = Data.getAppointment(id);

            if (a != null) {
                appointmentDoctorIdField.setText(String.valueOf(a.getDoctorId()));
                appointmentPatientNameField.setText(a.getPatientName());
                appointmentDateTimeField.setText(a.getDateTime());
                bottomTextArea.setText("Appointment loaded:\n" + a);
                statusLabel.setText("Appointment loaded.");
            } else {
                statusLabel.setText("Appointment not found.");
                statusLabel.setStyle("-fx-text-fill: red;");
            }
        } catch (Exception e) {
            statusLabel.setText("Invalid appointment ID.");
            statusLabel.setStyle("-fx-text-fill: red;");
        }
    }
    @FXML
    private void handleUpdateAppointment() {
        try {
            int id = Integer.parseInt(appointmentIdField.getText());
            int doctorId = Integer.parseInt(appointmentDoctorIdField.getText());
            String patientName = appointmentPatientNameField.getText();
            String dateTime = appointmentDateTimeField.getText();

            if (!Data.appointmentExists(id)) {
                statusLabel.setText("Appointment ID not found.");
                statusLabel.setStyle("-fx-text-fill: red;");
                return;
            }

            Appointment updated = new Appointment(id, doctorId, patientName, dateTime);
            Data.storeAppointment(updated);

            statusLabel.setText("Appointment updated.");
            statusLabel.setStyle("-fx-text-fill: green;");
            bottomTextArea.setText("Updated Appointment:\n" + updated);

        } catch (Exception e) {
            statusLabel.setText("Error updating appointment.");
            statusLabel.setStyle("-fx-text-fill: red;");
        }
    }






}
