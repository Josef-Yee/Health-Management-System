/**
 * Testing.java
 *
 * This class contains unit tests for the Hospital Management System.
 * It uses JUnit 5 to test core functionalities in the Data class such as:
 * - Billing creation and updates
 * - Patient and staff management
 * - Appointment scheduling
 * - Inventory management
 *
 * The tests verify that data is correctly added, updated, removed, and retrieved.
 * They help ensure reliability and correctness of business logic through automated validation.
 *
 * Authors: Josef Yee, Anneth Maziku, Revathi Mudimela
 * Course: CPSC 233 – Final Project
 */


package Testing;

import org.junit.jupiter.api.Test;


import Data.Data;
import Data.Billing;
import Data.Staff;
import Data.Appointment;

import static org.junit.jupiter.api.Assertions.*;



public class Testing {

    @Test
    public void billsPaidTest() {
        Data.storeNewBill(25, 520.5, true);
        Boolean actual = Data.paidBilling(25);
        assertTrue(actual);
    }
    @Test
    public void billsPaidTest2() {
        Data.storeNewBill(0, 23.95, false);
        Billing billing = Data.getBilling(0);
        Double actual = billing.getCost();
        assertEquals(23.95, actual);
    }
    @Test
    public void billsPaidTest3() {
        Data.storeNewBill(25, 520.5, true);
        Billing billing = Data.getBilling(25);
        Double actual = billing.getCost();
        assertEquals(520.5, actual);
    }
    @Test
    public void billsPaidTest4() {
        Data.storeNewBill(25, 520.5, true);
        Data.storeNewBill(25, 25.6, false);
        Data.storeNewBill(25, 13.5, true);
        assertEquals(13.5, Data.getBilling(25).getCost());
    }
    @Test
    public void billsPaidTest5() {
        Data.storeNewBill(25, 520.5, true);
        Data.storeNewBill(25, 25.6, false);
        Data.storeNewBill(25, 13.5, true);
        Boolean actual = Data.paidBilling(25);
        assertTrue(actual);
    }

    @Test
    public void testStoreMultipleBills() {
        Data.storeNewBill(1, 100.0, true);
        Data.storeNewBill(2,250.00,false);
        Data.storeNewBill(2, 200.0, true);
        Data.storeNewBill(3, 300.0, true);

        assertEquals(100.0, Data.getBilling(1).getCost(), "First bill should have amount 100.0.");
        assertEquals(200.0, Data.getBilling(2).getCost(), "Second bill should have amount 200.0.");
        assertEquals(300.0, Data.getBilling(3).getCost(), "Third bill should have amount 300.0.");
        assertTrue(Data.getBilling(1).billPaid());
        assertTrue(Data.getBilling(2).billPaid());
        assertTrue(Data.getBilling(3).billPaid());
    }
    @Test
    public void testMultipleEntriesForPaidList() {
        Data.storeNewBill(5, 100.0, true);
        Data.storeNewBill(6, 200.0, false);
        Data.storeNewBill(7, 300.0, true);
        Data.storeNewBill(8, 400.0, true);

        assertEquals(100.0, Data.getBilling(5).getCost(), "Bill ID 5 should have amount 100.0.");
        assertEquals(200.0, Data.getBilling(6).getCost(), "Bill ID 6 should have amount 200.0.");
        assertEquals(300.0, Data.getBilling(7).getCost(), "Bill ID 7 should have amount 300.0.");
        assertEquals(400.0, Data.getBilling(8).getCost(), "Bill ID 8 should have amount 400.0.");
        assertTrue(Data.getBilling(5).billPaid(), "Bill ID 5 should be marked as paid.");
        assertFalse(Data.getBilling(6).billPaid(), "Bill ID 6 should not be marked as paid.");
        assertTrue(Data.getBilling(7).billPaid(), "Bill ID 7 should be marked as paid.");
        assertTrue(Data.getBilling(8).billPaid(), "Bill ID 8 should be marked as paid.");
    }
    @Test
    public void testOverwriteBillWithDifferentStatus() {
        Data.storeNewBill(20, 600.0, false);
        Data.storeNewBill(20, 800.0, true); // Overwrites the bill amount and makes it paid.
        assertEquals(800.0, Data.getBilling(20).getCost(), "Bill ID 20 should be updated to amount 800.0.");
        assertTrue(Data.getBilling(20).billPaid(), "Bill ID 20 should be marked as paid.");
    }
    //  Add a new patient with valid details
    @Test
    public void testAddNewPatient() {
        Data.addPatient("Alice" ,18, "F", "Drive", "350-402-2405", "Flu", 1);

        assertTrue(Data.patientExists(1), "Patient should be added successfully.");
        assertEquals("Alice", Data.getPatient(1).getName(), "Patient name should be Alice.");
        assertEquals(18, Data.getPatient(1).getAge(), "Patient age should be 18.");
        assertEquals("F", Data.getPatient(1).getGender(), "Gender should be F.");
        assertEquals("Drive", Data.getPatient(1).getAddress(), "Gender should be Drive.");
        assertEquals("350-402-2405", Data.getPatient(1).getPhoneNumber(), "Phone number should be 350-402-2405.");
        assertEquals("Flu", Data.getPatient(1).getDiagnosis(), "Diagnosis should be Flu.");
    }

    //  View patients when list is empty
    @Test
    public void testViewPatientsWhenEmpty() {
        assertTrue(Data.patientsID.isEmpty(), "Patient list should be empty.");
    }

    //  Remove a patient that exists
    @Test
    public void testRemoveExistingPatient() {
        Data.addPatient("Josef", 18, "F", "Drive", "350-402-2405", "Flu", 1);

        Data.patientsID.remove(1);
        assertFalse(Data.patientExists(1), "Patient should be removed successfully.");
    }
    @Test
    public void testAddAppointment(){
        Appointment a = new Appointment(1, 1, "Josef", "05/15/10:45am");
        Data.storeAppointment(a);
        assertEquals(1, Data.getAppointment(1).getAppointmentId(), "Patient should be added successfully.");
        assertEquals(1, Data.getAppointment(1).getDoctorId(), "Doctor should be added successfully.");
        assertEquals("Josef", Data.getAppointment(1).getPatientName(), "Name should be added successfully.");
        assertEquals("05/15/10:45am", Data.getAppointment(1).getDateTime());
    }
    @Test
    public void testRemoveAppointment(){
        Data.storeAppointment(new Appointment(1, 1, "Josef", "05/15/10:45am"));
        Data.removeAppointment(1);
        assertFalse(Data.patientExists(1), "Patient should be removed successfully.");
    }
    @Test
    public void testAppointmentExists() {
        Data.storeAppointment(new Appointment(1, 1, "Josef", "05/15/10:45am"));
        assertTrue(Data.appointmentExists(1));
    }
    @Test
    public void testAddInventory(){
        Data.storeInventory("Advil", 250);
        assertEquals(250, Data.getInventory("Advil"), "Inventory should be added successfully.");
    }
    @Test
    public void testremoveInventory(){
        Data.storeInventory("Advil", 250);
        Data.removeInventory("Advil");
        assertFalse(Data.inventoryExists("Advil"), "Inventory should be removed successfully.");
    }
    @Test
    public void testInventoryExists() {
        Data.storeInventory("Advil", 250);
        assertTrue(Data.inventoryExists("Advil"), "Inventory should be added successfully.");
    }
    @Test
    public void testAddStaff(){
        Staff staff = new Staff("Josef", "Janitor", 1);
        Data.storeStaff(staff);
        assertEquals("Josef", Data.staffMap.get(1).getName());
        assertEquals("Janitor", Data.staffMap.get(1).getRole());
        assertEquals(1, Data.staffMap.get(1).getId(), "Staff should be added successfully.");
    }
    @Test
    public void testRemoveStaff(){
        Staff staff = new Staff("Josef", "Janitor", 1);
        Data.storeStaff(staff);
        Data.staffMap.remove(staff.getId());
        assertTrue(Data.staffMap.isEmpty(), "Staff should be removed successfully.");
    }

    //  Enter non-integer value for patient ID
    @Test
    public void testInvalidPatientIDInput() {
        try {
            int invalidId = Integer.parseInt("abc");
            fail("Program should handle non-integer input properly.");
        } catch (NumberFormatException e) {
            assertTrue(true, "Handled invalid input correctly.");
        }
    }
}
