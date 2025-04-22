/**
 * HelloController.java
 * Controller class for the Hospital Management System GUI.
 *
 * This class handles user interaction with the GUI defined in hello-view.fxml.
 * It includes logic for managing patients, staff, appointments, doctors, billing, and inventory.
 *
 * Authors: Josef Yee, Anneth Maziku, Revathi Mudimela
 * Course: CPSC 233 Final Project
 */


package ca.ucalgary.finalprojectgui;

import Data.Billing;
import Data.Staff;
import Data.Data;
import Data.Doctor;
import Data.Appointment;
import Data.Patient;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.stage.FileChooser;

import java.io.File;

public class HelloController {

    private File currentSaveFile;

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

    @FXML private TextField patientIdField;
    @FXML private TextField patientNameField;
    @FXML private TextField patientAgeField;
    @FXML private TextField patientGenderField;
    @FXML private TextField patientAddressField;
    @FXML private TextField patientPhoneField;
    @FXML private TextField patientDiagnosisField;

    @FXML private TextField staffIdField;
    @FXML private TextField staffNameField;
    @FXML private TextField staffRoleField;

    @FXML private TextField inventoryMedicineField;
    @FXML private TextField inventoryQuantityField;


    private void showMainUI() {
        mainContentBox.setVisible(true);
    }

    /**
     * Hides all control panels, then shows the specified one.
     * @param visiblePane The AnchorPane (control panel) to show.
     */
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

    /**
     * Hides all central panels (main content display areas), then shows the one requested.
     * @param visiblePane The AnchorPane (central display panel) to show.
     */
    private void showCentralPanel(AnchorPane visiblePane) {
        patientsPanel.setVisible(false);
        pharmacyPanel.setVisible(false);
        doctorsPanel.setVisible(false);
        appointmentsPanel.setVisible(false);
        billingPanel.setVisible(false);
        staffPanel.setVisible(false);
        visiblePane.setVisible(true);
    }

    /**
     * Handles display logic when the user selects the Patients section.
     * Shows patient-related controls and content.
     */
    @FXML
    public void showPatientsPanel() {
        showMainUI();
        showControlPanel(patientControls);
        showCentralPanel(patientsPanel);
    }

    /**
     * Displays the Pharmacy panel and related controls.
     */
    @FXML
    public void showPharmacyPanel() {
        showMainUI();
        showControlPanel(pharmacyControls);
        showCentralPanel(pharmacyPanel);
    }

    /**
     * Displays the Doctors panel and related controls.
     */
    @FXML
    public void showDoctorsPanel() {
        showMainUI();
        showControlPanel(doctorControls);
        showCentralPanel(doctorsPanel);
    }

    /**
     * Displays the Appointments panel and related controls.
     */
    @FXML
    public void showAppointmentsPanel() {
        showMainUI();
        showControlPanel(appointmentControls);
        showCentralPanel(appointmentsPanel);
    }

    /**
     * Displays the Billing panel and related controls.
     */
    @FXML
    public void showBillingPanel() {
        showMainUI();
        showControlPanel(billingControls);
        showCentralPanel(billingPanel);
    }

    /**
     * Displays the Hospital Staff panel and related controls.
     */
    @FXML
    public void showHospitalStaffPanel(){
        showMainUI();
        showControlPanel(StaffControls);
        showCentralPanel(staffPanel);
    }



    /**
     * Displays the UI for adding a new bill.
     */
    @FXML
    public void showAddBillingPanel() {
        showMainUI();
        showControlPanel(addBillingControls);
    }

    /**
     * Displays the UI for viewing all bills.
     */
    @FXML
    public void showViewBillsPanel() {
        showMainUI();
        showControlPanel(viewBillingControls);
    }

    /**
     * Displays the UI for removing bills.
     */
    @FXML
    public void showRemoveBillsPanel() {
        showMainUI();
        showControlPanel(removeBillingControls);
    }

    @FXML
    void appointmentBackButton(ActionEvent event) {
        showMainUI();
        showControlPanel(appointmentControls);
        showCentralPanel(appointmentsPanel);
    }

    /**
     * Navigates back to the main billing panel.
     */
    @FXML
    void billingBackButton(ActionEvent event) {
        showMainUI();
        showControlPanel(billingControls);
        showCentralPanel(billingPanel);
    }



    /**
     *Clears all input fields related to appointments
     */
    @FXML
    private void handleClearAppointmentFields() {
        appointmentIdField.clear();
        appointmentDoctorIdField.clear();
        appointmentPatientNameField.clear();
        appointmentDateTimeField.clear();
        bottomTextArea.clear();
        statusLabel.setText("");// Reset status label
    }

    /**
     * Adds a new patient based on the text inputs
     */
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

            // Generate new appointment ID and store the appointment
            Appointment appointment = new Appointment(Data.appointmentIdCounter, doctorID, name, dateAndTime);
            Data.storeAppointment(appointment);
            bottomTextArea.clear();
            bottomTextArea.appendText("Appointment booked with ID: " + Data.appointmentIdCounter++);
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Displays all appointments in the bottom text area
     */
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

    /**
     *Loads a specific appointment by ID
     */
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

    /**
     *Removes an appointment using its ID
     */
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

    /**
     *Adds a new appointment with input values
     */
    @FXML
    private void handleAddAppointment() {
        try {
            int doctorId = Integer.parseInt(appointmentDoctorIdField.getText());
            String patientName = appointmentPatientNameField.getText();
            String dateTime = appointmentDateTimeField.getText();

            // Check if the doctor exists
            if (!Data.doctorMap.containsKey(doctorId)) {
                statusLabel.setText("Doctor ID not found.");
                statusLabel.setStyle("-fx-text-fill: red;");
                return;
            }

            // Check if the doctor already has an appointment at this time
            for (Appointment appointment : Data.getAllAppointments()) {
                if (appointment.getDoctorId() == doctorId && appointment.getDateTime().equalsIgnoreCase(dateTime)) {
                    statusLabel.setText("Conflict: Doctor already has an appointment at this time.");
                    statusLabel.setStyle("-fx-text-fill: red;");
                    return;
                }
            }

            // Generate new appointment ID
            int id = Data.appointmentIdCounter++;

            // Create and store the appointment
            Appointment appointment = new Appointment(id, doctorId, patientName, dateTime);
            Data.storeAppointment(appointment);

            // Update UI
            statusLabel.setText("Appointment added with ID: " + id);
            statusLabel.setStyle("-fx-text-fill: green;");
            bottomTextArea.setText("New Appointment:\n" + appointment);

            // Clear form
            handleClearAppointmentFields();

        } catch (Exception e) {
            statusLabel.setText("Failed to add appointment.");
            statusLabel.setStyle("-fx-text-fill: red;");
        }
    }

    /**
     *Removes an appointment using its ID
     */
    @FXML
    private void handleRemoveAppointment() {
        try {
            int id = Integer.parseInt(appointmentIdField.getText());
            if (Data.removeAppointment(id)) {
                // Successfully removed
                statusLabel.setText("Appointment removed.");
                statusLabel.setStyle("-fx-text-fill: green;");
                bottomTextArea.setText("Removed appointment with ID: " + id);
                handleClearAppointmentFields();
            } else {
                // Appointment ID not found
                statusLabel.setText("Appointment not found.");
                statusLabel.setStyle("-fx-text-fill: red;");
            }
        } catch (NumberFormatException e) {
            // Invalid ID format
            statusLabel.setText("Invalid appointment ID.");
            statusLabel.setStyle("-fx-text-fill: red;");
        }
    }

    /**
     * Displays all appointments in the bottom text area
     */
    @FXML
    private void handleViewAllAppointments() {
        var all = Data.getAllAppointments();

        if (all.isEmpty()) {
            statusLabel.setStyle("-fx-text-fill: black;");
            bottomTextArea.setText("No appointments in system.");
            statusLabel.setText("No appointments to show.");
            return;
        }

        // Build and display the list of appointments
        StringBuilder sb = new StringBuilder("Appointments:\n\n");
        for (Appointment a : all) {
            sb.append(a.toString()).append("\n");
        }

        bottomTextArea.setText(sb.toString());
        statusLabel.setStyle("-fx-text-fill: black;");
        statusLabel.setText("Viewing all appointments.");
    }

    /**
     *Loads a specific appointment by ID into input fields
     */
    @FXML
    private void handleLoadAppointmentById() {
        try {
            int id = Integer.parseInt(appointmentIdField.getText());
            Appointment a = Data.getAppointment(id);

            if (a != null) {
                // Populate fields with appointment data
                appointmentDoctorIdField.setText(String.valueOf(a.getDoctorId()));
                appointmentPatientNameField.setText(a.getPatientName());
                appointmentDateTimeField.setText(a.getDateTime());
                bottomTextArea.setText("Appointment loaded:\n" + a);
                statusLabel.setText("Appointment loaded.");
            } else {
                // Appointment not found
                statusLabel.setText("Appointment not found.");
                statusLabel.setStyle("-fx-text-fill: red;");
            }
        } catch (Exception e) {
            // Invalid or missing input
            statusLabel.setText("Invalid appointment ID.");
            statusLabel.setStyle("-fx-text-fill: red;");
        }
    }

    /**
     *Updates an existing appointment with new input values
     */
    @FXML
    private void handleUpdateAppointment() {
        try {
            int id = Integer.parseInt(appointmentIdField.getText());
            int doctorId = Integer.parseInt(appointmentDoctorIdField.getText());
            String patientName = appointmentPatientNameField.getText();
            String dateTime = appointmentDateTimeField.getText();

            // If the appointment doesn't exist
            if (!Data.appointmentExists(id)) {
                statusLabel.setText("Appointment ID not found.");
                statusLabel.setStyle("-fx-text-fill: red;");
                return;
            }

            // Create and save updated appointment
            Appointment updated = new Appointment(id, doctorId, patientName, dateTime);
            Data.storeAppointment(updated);

            // Notify user
            statusLabel.setText("Appointment updated.");
            statusLabel.setStyle("-fx-text-fill: green;");
            bottomTextArea.setText("Updated Appointment:\n" + updated);

        } catch (Exception e) {
            // Handle input errors
            statusLabel.setText("Error updating appointment.");
            statusLabel.setStyle("-fx-text-fill: red;");
        }
    }


    /**
     * Adds a new bill to the system.
     */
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

    /**
     * Displays all bills stored in the system.
     */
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

    /**
     * Looks up a bill by its ID and displays it.
     */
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


    /**
     * Removes a bill by its ID.
     */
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


    /**
     * Shows an "About" popup with author and contact information.
     */
    @FXML
    public void aboutPopup(ActionEvent actionEvent) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Hospital Management System");
        alert.setHeaderText("Message");
        alert.setContentText("This Hospital Management System helps store and track data related to patients, doctors, " +
                "staff, appointments, billing, and inventory.\n\n" +
                "Authors: Josef Yee, Anneth Maziku, Revathi Mudimela.\n" +
                "Emails: josef.yee@ucalgary.ca, anneth.maziku@ucalgary.ca, revathi.mudimela@ucalgary.ca ");
        alert.show();
    }

    /**
     * Closes the entire application.
     */

    @FXML
    public void exitApp(ActionEvent actionEvent) {
        Platform.exit();
    }


    /**
     * Clears all fields related to staff data entry.
     */
    @FXML
    private void handleClearStaffFields() {
        staffIdField.clear();
        staffNameField.clear();
        staffRoleField.clear();
        bottomTextArea.clear();
        statusLabel.setText("");// Reset status label
    }

    /**
     * Adds a new staff member to the system with entered name and role.
     */
    @FXML
    private void handleAddStaff() {
        String name = staffNameField.getText();
        String role = staffRoleField.getText();

        // Validate fields are not empty
        if (name.isEmpty() || role.isEmpty()) {
            statusLabel.setStyle("-fx-text-fill: red;");
            statusLabel.setText("Please enter both name and role.");
            return;
        }

        // Assign ID and store staff
        int id = Data.staffIdCounter++;
        Staff newStaff = new Staff(name, role, id);
        Data.storeStaff(newStaff);

        // Show confirmation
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

    /**
     * Displays all staff members currently in the system.
     */
    @FXML
    private void handleViewAllStaff() {
        if (Data.staffMap.isEmpty()) {
            statusLabel.setStyle("-fx-text-fill: black;");
            bottomTextArea.setText("No staff in system.");
            statusLabel.setText("Viewing all Staff members.");
            return;
        }

        // Build and display staff list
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

    /**
     * Removes a staff member using their ID.
     */
    @FXML
    private void handleRemoveStaff() {
        try {
            // Parse the ID entered by the user
            int id = Integer.parseInt(staffIdField.getText());
            Staff removed = Data.staffMap.remove(id);// Attempt to remove the staff member from the map

            if (removed != null) {
                // If removal was successful, display the removed staff details
                bottomTextArea.setText("Removed staff:\n" + removed.toString());
                statusLabel.setStyle("-fx-text-fill: green;");
                statusLabel.setText(" Staff removed.");
                handleClearStaffFields();
            } else {
                // If no staff member exists with that ID, show error message
                statusLabel.setStyle("-fx-text-fill: red;");
                statusLabel.setText(" No staff found with ID: " + id);
            }
        } catch (NumberFormatException e) {
            // If the entered ID is not a valid number
            statusLabel.setStyle("-fx-text-fill: red;");
            statusLabel.setText("Invalid ID.");
        }
    }

    /**
     * Loads a staff member’s details into the form using their ID.
     */
    @FXML
    private void handleLoadStaffById() {
        try {
            int id = Integer.parseInt(staffIdField.getText()); // Get the ID input from the text field
            Staff s = Data.staffMap.get(id); // Look up the staff member from the map using the ID

            if (s != null) {
                // If the staff exists, fill in the fields with their data
                staffNameField.setText(s.getName());
                staffRoleField.setText(s.getRole());
                bottomTextArea.setText("Staff loaded:\n" + s);
                statusLabel.setStyle("-fx-text-fill: green;");
                statusLabel.setText("Staff loaded.");
            } else {
                // If the staff does not exist, show an error message
                statusLabel.setStyle("-fx-text-fill: red;");
                statusLabel.setText("No staff with ID: " + id);
            }
        } catch (NumberFormatException e) {
            // If the ID entered is not a valid number, show an error
            statusLabel.setStyle("-fx-text-fill: red;");
            statusLabel.setText("Invalid ID format.");
        }

    }


    /**
     *Clears all doctor-related input fields and the output areas.
     */
    @FXML
    private void handleClearDoctorFields() {
        doctorIdField.clear();
        doctorNameField.clear();
        doctorSpecializationField.clear();
        bottomTextArea.clear();
        statusLabel.setText("");// Reset status label
    }

    /**
     *  Adds a new doctor based on a staff member's ID and entered specialization.
     */
    @FXML
    private void handleAddDoctor() {
        try {
            int id = Integer.parseInt(doctorIdField.getText());

            Staff staff = Data.staffMap.get(id);

            // Verify staff ID exists and belongs to a doctor
            if (staff == null || !staff.getRole().equalsIgnoreCase("Doctor")) {
                statusLabel.setStyle("-fx-text-fill: red;");
                statusLabel.setText("Staff ID not found or not a doctor.");
                return;
            }

            // Check if doctor already exists
            if (Data.doctorMap.containsKey(id)) {
                statusLabel.setStyle("-fx-text-fill: red;");
                statusLabel.setText("Doctor already exists with ID: " + id);
                return;
            }

            // Set name field and store doctor with specialization
            doctorNameField.setText(staff.getName());
            String specialization = doctorSpecializationField.getText();
            Doctor doctor = new Doctor(staff, specialization);
            Data.storeDoctor(doctor);

            // Show confirmation
            statusLabel.setStyle("-fx-text-fill: green;");
            statusLabel.setText("Doctor added with ID: " + id);
            bottomTextArea.setText("New doctor:\n" + doctor);


        } catch (NumberFormatException e) {
            statusLabel.setStyle("-fx-text-fill: red;");
            statusLabel.setText(" Invalid ID format.");
        }
    }

    /**
     * Removes a doctor using the entered doctor ID.
     */
    @FXML
    private void handleRemoveDoctor() {
        try {
            int id = Integer.parseInt(doctorIdField.getText());
            Doctor removed = Data.doctorMap.remove(id);


            if (removed != null) {
                // Successfully removed
                bottomTextArea.setText("Doctor removed:\n" + removed);
                statusLabel.setStyle("-fx-text-fill: green;");
                statusLabel.setText("Doctor removed.");
                handleClearDoctorFields();
            } else {
                //ID not found
                statusLabel.setStyle("-fx-text-fill: red;");
                statusLabel.setText(" Doctor not found with ID: " + id);
            }
        } catch (NumberFormatException e) {
            statusLabel.setStyle("-fx-text-fill: red;");
            statusLabel.setText(" Invalid ID.");
        }
    }

    /**
     *Displays all doctors currently stored in the system.
     */
    @FXML
    private void handleViewAllDoctors() {
        var all = Data.getAllDoctors();

        if (all.isEmpty()) {
            statusLabel.setStyle("-fx-text-fill: black;");
            bottomTextArea.setText("No doctors in system.");
            statusLabel.setText("Viewing all doctors");
            return;
        }

        // Build and show list of all doctors
        StringBuilder sb = new StringBuilder("Doctors:\n\n");
        for (Doctor d : all) {
            sb.append(d.toString()).append("\n");
        }
        bottomTextArea.setText(sb.toString());
        statusLabel.setStyle("-fx-text-fill: black;");
        statusLabel.setText("Viewing all doctors");
    }

    /**
     *Updates a doctor's specialization using their ID.
     */
    @FXML
    private void handleUpdateDoctor() {
        try {
            int id = Integer.parseInt(doctorIdField.getText());
            Doctor oldDoctor = Data.getDoctor(id);

            if (oldDoctor == null) {
                statusLabel.setText("Doctor not found.");
                return;
            }

            // Keep the name from old record, update specialization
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

    /**
     *Loads a doctor's data from the system using the entered ID.
     */
    @FXML
    private void handleLoadDoctorById() {
        try {
            int id = Integer.parseInt(doctorIdField.getText());
            Doctor doc = Data.getDoctor(id);

            if (doc != null) {
                // Populate fields with doctor data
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

    /**
     *Clears all patient input fields and the display area
     */
    @FXML
    private void handleClearPatientFields() {
        patientIdField.clear();
        patientNameField.clear();
        patientAgeField.clear();
        patientGenderField.clear();
        patientAddressField.clear();
        patientPhoneField.clear();
        patientDiagnosisField.clear();
        bottomTextArea.clear();
        statusLabel.setText("");// Reset status label
    }

    /**
     * Adds a new patient based on the text inputs
     */
    @FXML
    private void handleAddPatient() {
        try {
            // Collect input data
            String name = patientNameField.getText();
            int age = Integer.parseInt(patientAgeField.getText());
            String gender = patientGenderField.getText();
            String address = patientAddressField.getText();
            String phone = patientPhoneField.getText();
            String diagnosis = patientDiagnosisField.getText();

            int id = Data.patientIdCounter++; // Auto-increment patient ID

            // Attempt to add patient to data structure
            boolean added = Data.addPatient(name, age, gender, address, phone, diagnosis, id);

            if (added) {
                // Display success
                statusLabel.setText("Patient added.");
                statusLabel.setStyle("-fx-text-fill: green;");
                bottomTextArea.setText("Patient added:\nID: " + id + "\nName: " + name);
            } else {
                statusLabel.setText("Patient ID already exists.");
                statusLabel.setStyle("-fx-text-fill: red;");
            }
        } catch (Exception e) {
            // Catch general input errors
            statusLabel.setText("Error adding patient.");
            statusLabel.setStyle("-fx-text-fill: red;");
        }
    }

    /**
     * Removes a patient using their ID
     */
    @FXML
    private void handleRemovePatient() {
        try {
            int id = Integer.parseInt(patientIdField.getText());// Get ID from input
            if (Data.patientsID.remove(id) != null) {
                // Patient removed successfully
                statusLabel.setText("Patient removed.");
                statusLabel.setStyle("-fx-text-fill: green;");
                bottomTextArea.setText("Patient with ID " + id + " removed.");
                handleClearPatientFields();// Clear fields after removal
            } else {
                // No patient with given ID
                statusLabel.setText("No patient found with ID.");
                statusLabel.setStyle("-fx-text-fill: red;");
            }
        } catch (NumberFormatException e) {
            statusLabel.setText("Invalid ID.");
            statusLabel.setStyle("-fx-text-fill: red;");
        }
    }

    /**
     *Displays all patients in the system
     */
    @FXML
    private void handleViewAllPatients() {
        var all = Data.getAllPatients(); // Get all patient objects

        if (all.isEmpty()) {
            // No patients to display
            statusLabel.setStyle("-fx-text-fill: black;");
            bottomTextArea.setText("No Patients in system.");
            statusLabel.setText("No Patients to show.");
            return;
        }

        // Build and display patient list
        StringBuilder sb = new StringBuilder("All Patients:\n\n");
        for (Patient p : Data.getAllPatients()) {
            sb.append(p).append("\n");
        }

        bottomTextArea.setText(sb.toString());
        statusLabel.setStyle("-fx-text-fill: black;");
        statusLabel.setText("Viewing all patients.");
    }

    /**
     *Loads a specific patient's data into input fields by ID
     */
    @FXML
    private void handleLoadPatientById() {
        try {
            int id = Integer.parseInt(patientIdField.getText());
            Patient patient = Data.getPatient(id);// get patient ID

            if (patient != null) {
                // Populate form fields with patient data
                patientNameField.setText(patient.getName());
                patientAgeField.setText(String.valueOf(patient.getAge()));
                patientGenderField.setText(patient.getGender());
                patientAddressField.setText(patient.getAddress());
                patientPhoneField.setText(patient.getPhoneNumber());
                patientDiagnosisField.setText(patient.getDiagnosis());

                statusLabel.setText("Patient loaded.");
                bottomTextArea.setText("Patient loaded:\n" + patient);
            } else {
                statusLabel.setText("Patient not found.");
                statusLabel.setStyle("-fx-text-fill: red;");
            }
        } catch (NumberFormatException e) {
            statusLabel.setText("Invalid ID.");
            statusLabel.setStyle("-fx-text-fill: red;");
        }
    }

    /**
     *Updates an existing patient's data
     */
    @FXML
    private void handleUpdatePatient() {
        try {
            int id = Integer.parseInt(patientIdField.getText());
            Patient existing = Data.getPatient(id);

            // Check if patient exists
            if (existing == null) {
                statusLabel.setText("Patient not found.");
                statusLabel.setStyle("-fx-text-fill: red;");
                return;
            }

            // Collect updated values
            String name = patientNameField.getText();
            int age = Integer.parseInt(patientAgeField.getText());
            String gender = patientGenderField.getText();
            String address = patientAddressField.getText();
            String phone = patientPhoneField.getText();
            String diagnosis = patientDiagnosisField.getText();

            // Create updated patient and replace
            Patient updated = new Patient(name, age, gender, address, phone, diagnosis, id);
            Data.patientsID.put(id, updated); // Replace in the form

            statusLabel.setText("Patient updated.");
            statusLabel.setStyle("-fx-text-fill: green;");
            bottomTextArea.setText("Patient updated:\n" + updated);

        } catch (NumberFormatException e) {
            statusLabel.setText("Invalid ID or input.");
            statusLabel.setStyle("-fx-text-fill: red;");
        }
    }



    /**
     * Handles loading all data from a CSV file into the program
     */
    @FXML
    private void handleLoadAllCSV() {
        // Open a file chooser to select a CSV file
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Load All Data");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("CSV Files", "*.csv"));

        // Show the open file dialog
        File file = fileChooser.showOpenDialog(statusLabel.getScene().getWindow());
        if (file != null) {
            try {
                // Load all data using the selected file
                Data.loadEverythingFromCSV(file);
                currentSaveFile = file;// Set this as the current save file
                statusLabel.setText("Data loaded successfully!");
            } catch (Exception e) {
                // Show error message if loading fails
                statusLabel.setText("Error loading data.");
            }
        }
    }

    /**
     * Handles saving to the current save file, or opens save-as dialog if not yet saved
     */
    @FXML
    private void handleSave() {
        if (currentSaveFile == null) {
            // If no file has been saved yet, go to "Save As"
            handleSaveAllCSV();
        } else {
            // Ask user to confirm overwriting the existing file
            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
            confirm.setHeaderText("Overwrite " + currentSaveFile.getName() + "?");
            confirm.setContentText("Do you want to save changes to this file?");
            confirm.showAndWait();

            // If user clicks OK, save to the current file
            if (confirm.getResult() == ButtonType.OK) {
                Data.saveEverythingToCSV(currentSaveFile);
                statusLabel.setStyle("-fx-text-fill: green;");
                statusLabel.setText("Saved to: " + currentSaveFile.getName());
            } else {
                // If user cancels, update status label
                statusLabel.setStyle("-fx-text-fill: black;");
                statusLabel.setText("Save cancelled.");
            }
        }
    }


    /**
     * Handles the "Save As" functionality — lets the user pick a new file to save to
     */
    @FXML
    private void handleSaveAllCSV() {
        // Open a file chooser to select a location and name for the new CSV
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save All Data");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("CSV Files", "*.csv"));

        // Show the save file dialog
        File file = fileChooser.showSaveDialog(statusLabel.getScene().getWindow());
        if (file != null) {
            try {
                // Save all data to the selected file
                Data.saveEverythingToCSV(file);
                currentSaveFile = file;
                statusLabel.setText("All data saved successfully!");
            } catch (Exception e) {
                // Show error if saving fails
                statusLabel.setText("Error saving data.");
            }
        }
    }

    /**
     * Called from HelloApplication.java to display a message on startup.
     */
    public void setStatus(String message, boolean success) {
        statusLabel.setText(message);
        statusLabel.setStyle(success ? "-fx-text-fill: green;" : "-fx-text-fill: red;");
    }

    /**
     * Called from HelloApplication.java after loading from CSV to pass the file.
     */
    public void setCurrentSaveFile(File file) {
        this.currentSaveFile = file;
    }

    /**
     *
     */
    @FXML
    private void handleAddInventory() {
        String name = inventoryMedicineField.getText();
        try {
            int quantity = Integer.parseInt(inventoryQuantityField.getText());
            Data.storeInventory(name, quantity);
            statusLabel.setText("Medicine added: " + name);
            statusLabel.setStyle("-fx-text-fill: green;");
        } catch (NumberFormatException e) {
            statusLabel.setText("Invalid quantity.");
            statusLabel.setStyle("-fx-text-fill: red;");
        }
    }

    /**
     *Updates the quantity of an existing medicine in the inventory
     */
    @FXML
    private void handleUpdateInventory() {
        String name = inventoryMedicineField.getText(); // Get medicine name from input field
        try {
            int quantity = Integer.parseInt(inventoryQuantityField.getText());
            if (Data.inventoryExists(name)) {
                // If medicine exists, update its quantity
                Data.storeInventory(name, quantity);
                statusLabel.setText("Inventory updated.");
                statusLabel.setStyle("-fx-text-fill: green;");
            } else {
                // If medicine not found, show error
                statusLabel.setText("Medicine not found.");
                statusLabel.setStyle("-fx-text-fill: red;");
            }
        } catch (NumberFormatException e) {
            // If quantity is not a valid number
            statusLabel.setText("Invalid quantity.");
            statusLabel.setStyle("-fx-text-fill: red;");
        }
    }

    /**
     *Removes a medicine from the inventory by name
     */
    @FXML
    private void handleRemoveInventory() {
        String name = inventoryMedicineField.getText();// Get medicine name from input field
        if (Data.inventoryExists(name)) {
            // If medicine exists, remove it
            Data.removeInventory(name);
            statusLabel.setText("Removed " + name + " from inventory.");
            statusLabel.setStyle("-fx-text-fill: green;");
        } else {
            // If medicine not found, show error
            statusLabel.setText("Medicine not found.");
            statusLabel.setStyle("-fx-text-fill: red;");
        }
    }

    /**
     *Displays all inventory items and their quantities in the bottom text area
     */
    @FXML
    private void handleViewAllInventory() {
        StringBuilder sb = new StringBuilder("Inventory List:\n\n");
        if (Data.inventory.isEmpty()) {
            sb.append("No inventory items.");
        } else {
            // Loop through inventory and build output string
            for (String med : Data.inventory.keySet()) {
                sb.append("Medicine: ").append(med)
                        .append(", Quantity: ").append(Data.getInventory(med))
                        .append("\n");
            }
        }
        bottomTextArea.setText(sb.toString());
    }

    /**
     * Clears the medicine name, quantity fields, and the display area
     */
    @FXML
    private void handleClearInventoryFields() {
        inventoryMedicineField.clear();
        inventoryQuantityField.clear();
        bottomTextArea.clear();
        statusLabel.setText("");// Reset status label
    }

    /**
     *Loads a medicine's quantity into the text field if it exists
     */
    @FXML
    private void handleLoadMedicineByName() {
        String name = inventoryMedicineField.getText();  // Get medicine name from input
        if (Data.inventoryExists(name)) {
            // If found, display its quantity
            int quantity = Data.getInventory(name);
            inventoryQuantityField.setText(String.valueOf(quantity));
            bottomTextArea.setText("Loaded: " + name + " | Quantity: " + quantity);
            statusLabel.setText("Medicine loaded.");
            statusLabel.setStyle("-fx-text-fill: green;");
        } else {
            // If not found, show error
            statusLabel.setText("Medicine not found.");
            statusLabel.setStyle("-fx-text-fill: red;");
        }
    }
}
