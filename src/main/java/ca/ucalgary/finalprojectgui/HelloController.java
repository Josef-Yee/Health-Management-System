package ca.ucalgary.finalprojectgui;

import Data.Patient;
import Data.Data;
import Data.Staff;
import Data.Doctor;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;


import java.util.ArrayList;

public class HelloController {

    @FXML private TextField doctorIdField;
    @FXML private TextField doctorNameField;
    @FXML private TextField doctorSpecializationField;

    @FXML private HBox mainContentBox;
    @FXML private TextArea bottomTextArea;
    @FXML private Label statusLabel;

    @FXML private AnchorPane patientControls;
    @FXML private AnchorPane pharmacyControls;
    @FXML private AnchorPane doctorControls;
    @FXML private AnchorPane appointmentControls;
    @FXML private AnchorPane billingControls;
    @FXML private AnchorPane StaffControls;

    @FXML private AnchorPane patientsPanel;
    @FXML private AnchorPane pharmacyPanel;
    @FXML private AnchorPane doctorsPanel;
    @FXML private AnchorPane appointmentsPanel;
    @FXML private AnchorPane billingPanel;
    @FXML private AnchorPane staffPanel;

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
    public void showHospitalStaffPanel(){
        showMainUI();
        showControlPanel(StaffControls);
        showCentralPanel(staffPanel);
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
    private void handleClearDoctorFields() {
        doctorIdField.clear();
        doctorNameField.clear();
        doctorSpecializationField.clear();
    }


    @FXML
    private void handleAddDoctor() {
        try {
            int id = Integer.parseInt(doctorIdField.getText());

            Staff staff = Data.staffMap.get(id);
            if (staff == null || !staff.getRole().equalsIgnoreCase("Doctor")) {
                statusLabel.setText("Staff ID not found or not a doctor.");
                return;
            }

            if (Data.doctorMap.containsKey(id)) {
                statusLabel.setText("Doctor already exists with ID: " + id);
                return;
            }

            String specialization = doctorSpecializationField.getText();
            Doctor doctor = new Doctor(staff, specialization);
            Data.storeDoctor(doctor);

            statusLabel.setText("Doctor added with ID: " + id);
            bottomTextArea.setText("New doctor:\n" + doctor);
            handleClearDoctorFields();

        } catch (NumberFormatException e) {
            statusLabel.setText(" Invalid ID format.");
        }
    }
    @FXML
    private void handleViewAllDoctors() {
        var all = Data.getAllDoctors();

        if (all.isEmpty()) {
            bottomTextArea.setText("No doctors in system.");
            return;
        }

        StringBuilder sb = new StringBuilder("Doctors:\n\n");
        for (Doctor d : all) {
            sb.append(d.toString()).append("\n");
        }
        bottomTextArea.setText(sb.toString());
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
                statusLabel.setText("Doctor not found with ID: " + id);
            }
        } catch (NumberFormatException e) {
            statusLabel.setText("Invalid ID.");
        }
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

            String specialization = doctorSpecializationField.getText();
            Doctor updated = new Doctor(Data.staffMap.get(id), specialization);
            Data.storeDoctor(updated);

            bottomTextArea.setText("Doctor updated:\n" + updated);
            statusLabel.setText("Doctor specialization updated.");

        } catch (Exception e) {
            statusLabel.setText("Error: " + e.getMessage());
        }
    }
    @FXML
    private void handleRemoveDoctor() {
        try {
            int id = Integer.parseInt(doctorIdField.getText());
            Doctor removed = Data.doctorMap.remove(id);

            if (removed != null) {
                bottomTextArea.setText("Doctor removed:\n" + removed);
                statusLabel.setText("Doctor removed.");
                handleClearDoctorFields();
            } else {
                statusLabel.setText(" Doctor not found with ID: " + id);
            }
        } catch (NumberFormatException e) {
            statusLabel.setText(" Invalid ID.");
        }
    }
    @FXML
    private void handleAddStaff() {
        String name = staffNameField.getText();
        String role = staffRoleField.getText();

        if (name.isEmpty() || role.isEmpty()) {
            statusLabel.setText("Please enter both name and role.");
            return;
        }
        int id = Data.staffIdCounter++;
        Staff newStaff = new Staff(name, role, id);
        Data.storeStaff(newStaff);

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
            bottomTextArea.setText("No staff in system.");
            return;
        }

        StringBuilder sb = new StringBuilder("All Staff:\n\n");
        for (Staff s : Data.staffMap.values()) {
            sb.append("ID: ").append(s.getId())
                    .append(" | Name: ").append(s.getName())
                    .append(" | Role: ").append(s.getRole())
                    .append("\n");
        }

        bottomTextArea.setText(sb.toString());
    }
    @FXML
    private void handleLoadStaffById() {
        try {
            int id = Integer.parseInt(staffIdField.getText());
            Staff s = Data.staffMap.get(id);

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
    private void handleRemoveStaff() {
        try {
            int id = Integer.parseInt(staffIdField.getText());
            Staff removed = Data.staffMap.remove(id);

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
    private void handleClearStaffFields() {
        staffIdField.clear();
        staffNameField.clear();
        staffRoleField.clear();
    }











}
