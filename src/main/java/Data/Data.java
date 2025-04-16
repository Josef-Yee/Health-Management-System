package Data;

import java.io.*;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

public class Data {
    //These all store the different objects in ArrayLists and HashMaps
    private static final ArrayList<Billing> billings = new ArrayList<>();
    public static final HashMap<Integer, Billing> billsID = new HashMap<>();

    private static final ArrayList<Patient> patients = new ArrayList<>();
    public static final HashMap<Integer, Patient> patientsID = new HashMap<>();
    public static int patientIdCounter = 1;


    public static HashMap<Integer, Appointment> appointments = new HashMap<>();
    public static int appointmentIdCounter = 1;

    public static HashMap<Integer, Staff> staffMap = new HashMap<>();
    public static int staffIdCounter = 1;

    public static HashMap<Integer, Doctor> doctorMap = new HashMap<>();

    public static HashMap<String, Integer> inventory = new HashMap<>();

    //checks if the billing exists and returns true or false
    private static boolean checkBillingExists(int id){
        return billingExists(id);
    }
    public static boolean billingExists(int id){
        return billsID.containsKey(id);
    }
    //returns the information corresponding with the object
    public static Billing getBilling(int id){
        return billsID.get(id);
    }
    //checks if the bill is paid or not
    public static boolean paidBilling(int id){
        return getBilling(id).billPaid();
    }
    //stores new Data.Billing object inside of an arraylist and then puts that object inside a HashMap with a its corresponding id
    public static boolean storeNewBill(int id, double ammount, boolean success){
        Billing billing = new Billing(id, ammount, success);
        //checks if the Bill exists, if it doesnt, create a new bill, if it does, replaces the information of the bill with that id
        if (!checkBillingExists((id))){
            billings.add(billing);
            billsID.put(id, billing);
            return true;
        }
        else{
            billings.remove(billsID.get(id));
            billings.add(billing);
            billsID.put(id, billing);
            return false;
        }
    }
    //gets all the bills
    public static ArrayList<Billing> getAllBillings(){
        ArrayList<Billing> temp = new ArrayList<>();
        for(Billing billing : billings){
            if(billingExists(billing.getId())){
                temp.add(billing);
            }
        }
        return temp;
    }

    // Checks if the patient exists
    private static boolean checkPatientExists(int id) {
        return patientExists(id);
    }
    //checks if patient exists
    public static boolean patientExists(int id){
        return patientsID.containsKey(id);
    }
    //gets all the patients
    public static ArrayList<Patient> getAllPatients(){
        ArrayList<Patient> temp = new ArrayList<>();
        for(Patient patient : patients){
            if(patientExists(patient.getId())){
                temp.add(patient);
            }
        }
        return temp;
    }
    //creates new patients if patient doesnt already exist and returns true, if the patient already exists then returns false
    public static boolean addPatient(String name, int age, String gender, String address, String phoneNumber, String diagnosis, int id){
        if(!patientExists(id)){
            Patient patient = new Patient(name, age, gender, address, phoneNumber, diagnosis, id);
            patients.add(patient);
            patientsID.put(id, patient);
            return true;
        }
        else{
            return false;
        }
    }
    //stores Data.Appointment object into a HashMap with the id given
    public static void storeAppointment(Appointment a) {
        appointments.put(a.getAppointmentId(), a);
    }
    //checks if appointment exists with that id
    public static boolean appointmentExists(int id){
        return appointments.containsKey(id);
    }
    //removes appointment with corresponding id
    public static boolean removeAppointment(int id) {
        return appointments.remove(id) != null;
    }
    //returns the information with corresponding appointment id
    public static Appointment getAppointment(int id) {
        return appointments.get(id);
    }
    //returns all the appointments in the collection
    public static Collection<Appointment> getAllAppointments() {
        return appointments.values();
    }

    //stores Staff object into a HashMap with the id given
    public static void storeStaff(Staff staff) {
        staffMap.put(staff.getId(), staff);
    }

    //stores Doctor object into a HashMap with the id given
    public static void storeDoctor(Doctor doctor) {
        doctorMap.put(doctor.getId(), doctor);
    }
    //returns the doctor information with corresponding id
    public static Doctor getDoctor(int id) {
        return doctorMap.get(id);
    }
    //returns all the doctors in the collection
    public static Collection<Doctor> getAllDoctors() {
        return doctorMap.values();
    }
    //removes the doctor with that id
    public static boolean removeDoctor(int id) {
        return doctorMap.remove(id) != null;
    }
    //stores the medicine and its amount into a HashMap
    public static void storeInventory(String medicine, int amount) {
        inventory.put(medicine, amount);
    }
    //returns the amount with the corresponding medicine
    public static int getInventory(String medicine) {
        return inventory.get(medicine);
    }
    //returns true if the corresponding medicine is in the HashMap
    public static boolean inventoryExists(String medicine) {
        return inventory.containsKey(medicine);
    }
    //removes the medicine from the HashMap
    public static void removeInventory(String medicine) {
        inventory.remove(medicine);
    }


    public static void saveStaffToFile(File fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (Staff s : staffMap.values()) {
                writer.write(s.getId() + "," + s.getName() + "," + s.getRole());
                writer.newLine();
            }
            System.out.println(" Staff saved to " + fileName);
        } catch (IOException e) {
            System.out.println("Error saving staff: " + e.getMessage());
        }
    }

    public static void loadStaffFromFile(File file) {
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");

                // Check for correct number of values
                if (parts.length < 3) {
                    System.out.println(" Skipping malformed line: " + line);
                    continue;
                }

                try {
                    int id = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();
                    String role = parts[2].trim();

                    Staff staff = new Staff(name, role, id);
                    staffMap.put(id, staff);

                    // Update ID counter to prevent duplicates
                    staffIdCounter = Math.max(staffIdCounter, id + 1);

                } catch (NumberFormatException e) {
                    System.out.println("Invalid ID on line: " + line);
                }
            }

            System.out.println(" Staff loaded from " + file.getName());

        } catch (IOException e) {
            System.out.println("Error loading staff: " + e.getMessage());
        }
    }







    public static void saveDoctorsToFile(File fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (Doctor d : doctorMap.values()) {
                String line = d.getId() + "," + d.getName() + "," + d.getSpecialization();
                writer.write(line);
                writer.newLine();
            }
            System.out.println("Doctors saved using BufferedWriter.");
        } catch (IOException e) {
            System.out.println("Error saving doctors: " + e.getMessage());
        }
    }
    public static void loadDoctorsFromFile(File fileName) {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");

                //Check if all 3 components are present
                if (parts.length < 3) {
                    System.out.println("Skipping malformed line: " + line);
                    continue;
                }

                try {
                    int id = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();
                    String specialization = parts[2].trim();

                    // Get the staff object linked to this doctor
                    Staff staff = staffMap.get(id);

                    if (staff != null && staff.getRole().equalsIgnoreCase("Doctor")) {
                        Doctor doctor = new Doctor(staff, specialization);
                        doctorMap.put(id, doctor);
                    } else {
                        System.out.println("Skipping doctor ID " + id + ": Staff not found or not a Doctor.");
                    }

                } catch (NumberFormatException e) {
                    System.out.println("Invalid ID on line: " + line);
                }
            }

            System.out.println(" Doctors loaded from " + fileName);
        } catch (IOException e) {
            System.out.println("Error loading doctors: " + e.getMessage());
        }
    }


    // Add new inventory item or update an existing one
    public static boolean addInventoryItem(String medicine, int amount) {
        if (inventory.containsKey(medicine)) {
            // Update the existing inventory
            int currentAmount = inventory.get(medicine);
            inventory.put(medicine, currentAmount + amount);
            return false; // Returning false to indicate an update
        } else {
            inventory.put(medicine, amount); // Add new item
            return true; // Added new item
        }
    }

    public static boolean addPatient(String name, int age, String gender, String address, String phoneNumber, String diagnosis, int id) {
        // Check if patient already exists with the given ID
        if (!patientExists(id)) {
            // If the patient does not exist, create a new Patient object
            Patient newPatient = new Patient(name, age, gender, address, phoneNumber, diagnosis, id);

            // Add the new patient to the patients list and map
            patients.add(newPatient);
            patientsID.put(id, newPatient);

            // Return true to indicate that the patient was added successfully
            return true;
        } else {
            // If the patient already exists, return false to indicate it was not added
            return false;
        }
    }

    public static boolean removePatient(int id) {
        if (patientExists(id)) {
            // Remove the patient from the patients list
            Patient patient = patientsID.get(id);
            patients.remove(patient);

            // Remove the patient from the patientsID map
            patientsID.remove(id);

            // Return true to indicate that the patient was removed successfully
            return true;
        } else {
            // Return false if the patient with the given ID does not exist
            return false;
        }
    }

    public static void storeInventory(Data.Inventory inventory) {
    }



    public static void addInventory(Inventory inventoryItem) {
        String medicine = inventoryItem.getMedicine();
        int quantity = inventoryItem.getQuantity();

        inventory.put(medicine, inventory.getOrDefault(medicine, 0) + quantity);
    }

    // Remove an inventory item
    public static boolean removeInventoryItem(String medicine) {
        if (inventory.containsKey(medicine)) {
            inventory.remove(medicine);
            return true; // Successfully removed
        }
        return false; // Item doesn't exist
    }

    // Check if an inventory item exists
    public static boolean inventoryExists(String medicine) {
        return inventory.containsKey(medicine);
    }

    // Get the quantity of a medicine
    public static int getInventoryQuantity(String medicine) {
        return inventory.getOrDefault(medicine, 0);
    }

    // List all inventory items
    public static HashMap<String, Integer> getAllInventoryItems() {
        return inventory; // Return the entire inventory
    }


}

