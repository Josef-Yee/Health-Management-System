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
    //gets the patient id
    public static Patient getPatient(int id){
        return patientsID.get(id);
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

    public static void saveEverythingToCSV(File file) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {

            // Patients
            for (Patient p : patientsID.values()) {
                writer.write("PATIENT," + p.getId() + "," + p.getName() + "," + p.getAge() + "," +
                        p.getGender() + "," + p.getAddress() + "," + p.getPhoneNumber() + "," +
                        p.getDiagnosis() + "\n");
            }

            // Staff
            for (Staff s : staffMap.values()) {
                writer.write("STAFF," + s.getId() + "," + s.getName() + "," + s.getRole() + "\n");
            }

            // Doctors
            for (Doctor d : doctorMap.values()) {
                writer.write("DOCTOR," + d.getId() + "," + d.getName() + "," + d.getSpecialization() + "\n");
            }

            // Appointments
            for (Appointment a : appointments.values()) {
                writer.write("APPOINTMENT," + a.getAppointmentId() + "," + a.getDoctorId() + "," +
                        a.getPatientName() + "," + a.getDateTime() + "\n");
            }

            // Billing
            for (Billing b : billsID.values()) {
                writer.write("BILLING," + b.getId() + "," + b.getCost() + "," + b.billPaid() + "\n");
            }

            //Inventory
            for (String medicine : inventory.keySet()) {
                int quantity = inventory.get(medicine);
                writer.write("INVENTORY," + medicine + "," +quantity );
                writer.newLine();
            }

            System.out.println("All data saved to CSV: " + file.getName());

        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    public static void loadEverythingFromCSV(File file) {
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",", -1);
                if (parts.length == 0) continue;

                String type = parts[0];

                switch (type) {
                    case "PATIENT":
                        if (parts.length >= 8) {
                            int id = Integer.parseInt(parts[1]);
                            String name = parts[2];
                            int age = Integer.parseInt(parts[3]);
                            String gender = parts[4];
                            String address = parts[5];
                            String phone = parts[6];
                            String diagnosis = parts[7];
                            Patient patient = new Patient(name, age, gender, address, phone, diagnosis, id);
                            patientsID.put(id, patient);
                            patients.add(patient);
                            patientIdCounter = Math.max(patientIdCounter, id + 1);
                        }
                        break;

                    case "STAFF":
                        if (parts.length >= 4) {
                            int id = Integer.parseInt(parts[1]);
                            String name = parts[2];
                            String role = parts[3];
                            Staff staff = new Staff(name, role, id);
                            storeStaff(staff);
                            staffIdCounter = Math.max(staffIdCounter, id + 1);
                        }
                        break;

                    case "DOCTOR":
                        if (parts.length >= 4) {
                            int id = Integer.parseInt(parts[1]);
                            String name = parts[2];
                            String specialization = parts[3];

                            Staff staff = staffMap.get(id);
                            if (staff == null) {
                                staff = new Staff(name, "Doctor", id);
                                storeStaff(staff);
                            }
                            storeDoctor(new Doctor(staff, specialization));
                        }
                        break;

                    case "APPOINTMENT":
                        if (parts.length >= 5) {
                            int id = Integer.parseInt(parts[1]);
                            int doctorId = Integer.parseInt(parts[2]);
                            String patientName = parts[3];
                            String dateTime = parts[4];
                            Appointment appointment = new Appointment(id, doctorId, patientName, dateTime);
                            appointments.put(id, appointment);
                            appointmentIdCounter = Math.max(appointmentIdCounter, id + 1);
                        }
                        break;

                    case "BILLING":
                        if (parts.length >= 4) {
                            int id = Integer.parseInt(parts[1]);
                            double amount = Double.parseDouble(parts[2]);
                            boolean paid = Boolean.parseBoolean(parts[3]);
                            Billing billing = new Billing(id, amount, paid);
                            billsID.put(id, billing);
                            billings.add(billing);
                        }
                        break;

                    case "INVENTORY":
                        if (parts.length >= 3) {
                            String name = parts[1];
                            int quantity = Integer.parseInt(parts[2]);
                            storeInventory(name,quantity);
                        }
                        break;

                }
            }

            System.out.println("All data loaded from CSV: " + file.getName());

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }




}

