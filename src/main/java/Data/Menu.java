package Data; /**
 * CPSC 233 Final Project Demo 1
 * @author Josef Yee, Anneth Maziku, Revathi Mudimela
 * @email josef.yee@ucalgary.ca, anneth.maziku@ucalgary.ca, revathi.mudimela@ucalgary.ca
 */


import java.io.File;
import java.util.*;

import static java.lang.Integer.parseInt;

public class Menu {

    private static File staffSaveFile;
    private static File doctorSaveFile;

    private static final Scanner scanner = new Scanner(System.in);
    private static final ArrayList<String> options = new ArrayList<>();


    // The static block initializes a list of strings added to the array list "options", since it's static, only runs once. (JY)
    static {
        options.add("Exit: ");
        options.add("Pharmacy Inventory: ");
        options.add("Patients: ");
        options.add("Doctors: ");
        options.add("Manage Appointments: ");
        options.add("Data.Billing: ");
        options.add("Hospital Staff: ");
        options.add("Save Details: ");
    }
    // a variable with the following message assigned to it. (JY)
    private static String optMessage = """
            Store and access Hospital Information Systems.
            \tMenu Options:
            """;
    //Adds the options onto the optMessage string. (JY)
    static {
        //StringBuilder is created and appends the optMessage to it. (JY)
        StringBuilder sb = new StringBuilder();
        sb.append(optMessage);
        //for loop that is looped x amount of times equivalent to the amount of options and appends the option number and option to string builder. (JY)
        for (int i = 0; i < options.size(); i++) {
            sb.append(String.format("\t%d. %s\n", i, options.get(i)));
        }
        //the StringBuilders contents are turned into a string and assigned back into optMessage
        optMessage = sb.toString();
    }

    /**
     * Displays the Menu system and handles user input (JY)
     */
    public static void menuPrint(File staffFile, File doctorFile) {

        staffSaveFile = staffFile;
        doctorSaveFile = doctorFile;
        //prints out the Menu and asks the user for an input. (JY)
        System.out.println(optMessage);
        String choice = scanner.nextLine();
        int option = parseInt(choice);
        //Runs the menu while the input isn't 0 (JY)
        while (option != 0) {
            //this is an output message for when a valid option is input. (JY)
            if(option > 0 && option < options.size()) {
                System.out.printf("Selected option: %d\n", option, options.get(option));
                System.out.println("Press any Enter key to continue...");
                scanner.nextLine();
            }
            //if option is any of these cases, then runs that designated function, if not then prints error message and runs the menu again. (JY)
            switch (option) {
                case 1 -> menuInventory();
                case 2 -> menuPatients();
                case 3 -> menuDoctors();
                case 4 -> menuAppointments();
                case 5 -> menuBilling();
                case 6 -> menuStaff();
                case 7 -> saveDetails();
                default -> System.out.printf("Option %d not recognized!%n", option);
            }
            System.out.println("Press any Enter key to see menu again...");
            scanner.nextLine();
            System.out.println(optMessage);
            choice = scanner.nextLine();
            option = parseInt(choice);
        }
        //if option is 0, then quits and outputs this message. (JY)
        System.out.printf("Thanks for using our system!%n");
    }

    /**
     * This function handles the patients in the hospital.
     */
    private static void menuPatients() {
        //Make's sure it loops till a one of the choices is made.
        while(true){
            //prints out the Menu and asks the user for an input.
            System.out.println("\nPatient Management:");
            System.out.println("\t1. Add new patient");
            System.out.println("\t2. View patient");
            System.out.println("\t3. Remove patient");
            System.out.println("\t4. Exit to main menu");
            System.out.print("Choose an Option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            //if option is any of these cases, then runs the specific function, if not then prints error message and runs the menu again.
            switch (choice){
                case 1 -> addPatient();
                case 2-> viewPatient();
                case 3 -> removePatient();
                case 4 ->{
                    return;
                }
                default -> System.out.println("Invalid choice, try again.");
            }

        }
    }

    //It gets the user details and assigns to an id, then stores it in a HashMap
    private static void addPatient(){
        System.out.print("Enter patient name: ");
        String Name = scanner.nextLine();
        System.out.print("Enter age: ");
        int Age = parseInt(scanner.nextLine());
        System.out.print("Enter gender: ");
        String Gender = scanner.nextLine();
        System.out.print("Enter address: ");
        String Address = scanner.nextLine();
        System.out.print("Enter phone number: ");
        String phoneNumber = scanner.nextLine();
        System.out.print("Enter symptoms/diagnosis: ");
        String diagnosis = scanner.nextLine();
        System.out.println("Enter Patient Id");
        int patientId = scanner.nextInt();  //Increases the id to make sure it's unique to each patient
        Data.addPatient(Name, Age, Gender, Address, phoneNumber, diagnosis, patientId);
        System.out.print("Patient added with ID: "+patientId);

    }

    //Outputs the patients in the system, if none it says no patient in the system
    private static void viewPatient() {
        if(Data.patientsID.isEmpty()){
            System.out.println("No patient in system");
        }else{
            System.out.println("Name        Age         Gender      Address         Phone Number        Diagnosis       Id");
            for (Patient patient : Data.getAllPatients()) {
                System.out.println(patient.toString());
            }
        }
    }

    //takes the Id, and removes the patient associated with it.
    private static void removePatient() {
        System.out.print("Enter patient ID to remove:");
        int patientId  = scanner.nextInt();
        if (Data.patientsID.remove(patientId) != null){
            System.out.println("Patient ID"+patientId+"removed.");
        }else{
            System.out.println("Patient not found.");//If the Id isn't found it will return this.
        }

    }

    /**
     * This function deals with the inventory
     */
    private static void menuInventory(){
        //Similar to patients, it loops till a choice made from printed options is selected
        while(true){
            System.out.println("\nPharmacy Inventory Management:");
            System.out.println("\t1. View Items in stock");
            System.out.println("\t2. Add New Medicine");
            System.out.println("\t3. Remove Medicine");
            System.out.println("\t4. Update Medicine Stock");
            System.out.println("\t5. Exit to Main Menu");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            //Then, it runs the specific function of that Method.
            switch (choice){
                case 1 -> viewStock();
                case 2 -> addStock();
                case 3 -> removeMedicine();
                case 4 -> updateStock();
                case 5 ->{
                    return;
                }
                default -> System.out.println("Invalid choice, try again");
            }

        }


    }
    //It prints out the medicine in stock, and leaves a message if there ins't any.
    private static void viewStock(){
        if (Data.inventory.isEmpty()){
            System.out.println("No Medicine in stock");
        }else{
            System.out.println("Current Medicine in stock:");
            Data.inventory.forEach((medicine, quantity)->
                    System.out.println(medicine+"- "+quantity+" units"));
        }
    }

    //Take the user details to store the medicine name as key, and its quantity as a value in a hashMap
    private static void addStock(){
        System.out.println("Enter medicine name:");
        String medicine = scanner.nextLine();
        System.out.println("Enter quantity");
        int quantity = scanner.nextInt();
        Data.storeInventory(medicine,quantity);
        System.out.println("Stock updated");

    }

    //Take the Medicine to check if present it the HashMap to remove its quantity basically saying it's out of stock.
    private static void removeMedicine(){
        System.out.print("Enter medicine name to remove:");
        String medicine = scanner.nextLine();
        if(Data.inventory.remove(medicine)!= null){
            System.out.println(medicine+" removed from stock.");
        }else{
            System.out.println("Medicine not found");//if the Medicine key isn't found
        }
    }

    //Take the Medicine name(HashMap key) to change its quantity (HashMap Value).
    private static void updateStock() {
        System.out.println("Enter medicine name:");
        String medicine = scanner.nextLine();
        if(Data.inventory.containsKey(medicine)){
            System.out.println("Enter new quantity:");
            int quantity= scanner.nextInt();
            Data.inventory.put(medicine, quantity);
            System.out.println("Stock updated");
        }else{
            System.out.print("Medicine not found");//if the Medicine name isn't found
        }
    }

    /**
     * This is the function for the staff menu. takes user input and redirects to another staff function. (JY)
     */
    private static void menuStaff() {
        // this creates an infinite loop until an option is chosen (JY)
        while (true) {
            //Prints out the menu and takes input (JY)
            System.out.println("Store and access Hospital Staff.\n\tStaff Options:");
            System.out.println("\t1. Add Staff Member: ");
            System.out.println("\t2. Remove Staff Member: ");
            System.out.println("\t3. Access Staff Member: ");
            System.out.println("\t4. Access Staff Members: ");
            System.out.println("\t5. Back to Main Menu");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            //if an input matches any of these, redirects to corresponding function. Inputting 4 returns you to the main menu and any other input besides the ones listed results in error message. (JY)
            switch (choice) {
                case 1 -> addStaffMember();
                case 2 -> removeStaffMember();
                case 3 -> accessStaffMember();
                case 4 -> accessStaffMembers();
                case 5 -> {return; }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    /**
     * Adds staff member with their position, name, and a corresponding ID. (JY)
     */
    private static void addStaffMember() {
        System.out.print("Enter Hospital Position: ");
        String role = scanner.nextLine();
        System.out.print("Enter Staff Member's Name: ");
        String name = scanner.nextLine();

        Staff staff = new Staff(name, role, Data.staffIdCounter);
        Data.storeStaff(staff);
        System.out.println("Staff added with ID: " + Data.staffIdCounter++);

    }

    /**
     * Asks what doctor id to remove and removes corresponding doctor. (JY)
     */
    private static void removeStaffMember() {
        System.out.print("Enter Doctor ID to remove: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        //checks if there is a staff at the inputted id, if there is, removes the doctor, if not, prints error message. (JY)
        if (Data.staffMap.remove(id) != null) {
            Data.doctorMap.remove(id);
            System.out.println("Staff removed successfully. If they are a Doctor, they are also removed from Doctors");
        } else {
            System.out.println("Staff ID not found.");
        }

    }

    private static void accessStaffMember() {
        System.out.print("Enter Staff ID to view: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // clear newline

        Staff staff = Data.staffMap.get(id);

        if (staff != null) {
            System.out.println("Staff Details:");
            System.out.println(staff);
        } else {
            System.out.println("Staff member with ID " + id + " not found.");
        }
    }

    /**
     * This outputs all staff members that were added, along with their Id, name, and position (JY)
     */
    private static void accessStaffMembers() {
        if (Data.staffMap.isEmpty()) {
            System.out.println("No staff found.");
            return;
        }

        //Create a list to sort by role + name
        List<Staff> staffList = new ArrayList<>(Data.staffMap.values());
        Collections.sort(staffList); // Uses compareTo() in Staff

        System.out.println("ID      Name                 Role");
        for (Staff s : staffList) {
            System.out.printf("%-7d %-20s %-15s%n", s.getId(), s.getName(), s.getRole());
        }
    }


    /**
     * This is the function for the billing menu. Takes user input and redirects to another billing function. (JY)
     */
    private static void menuBilling() {
        // this creates an infinite loop until an option is chosen (JY)
        while (true) {
            //Prints out the menu and takes input (JY)
            System.out.println("Store and access Hospital Bills.\n\tBill Options:");
            System.out.println("\t1. Store Hospital Bills: ");
            System.out.println("\t2. Remove Hospital Bills: ");
            System.out.println("\t3. Access Hospital Bills: ");
            System.out.println("\t4. Back to Main Menu");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            //if an input matches any of these, redirects to corresponding function. Inputting 4 returns you to the main menu and any other input besides the ones listed results in error message. (JY)
            switch (choice) {
                case 1 -> storeNewBill();
                case 2 -> removeBills();
                case 3 -> accessBills();
                case 4 -> {return; }
                default -> System.out.println("Invalid choice. Try again. ");
            }
        }
    }

    /**
     * this removes bills based on their ID. (JY)
     */
    private static void removeBills() {
        //The message that prints aswell as the ability to input. (JY)
        System.out.print("Enter Bill ID to remove: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        //Checks if bill at the inputted id has a value, if so, removes the bill and outputs a message, if not, prints error message. (JY)
        if (Data.billsID.remove(id) != null) {
            System.out.println("Bill " + id + " removed successfully.");
        } else {
            System.out.println("Bill not found.");
        }
    }
    /**
     * This outputs all bills that were added, along with their Id, the cost, and if it was paid or not (JY).
     */
    private static void accessBills(){
        //this variable is used to index the paid arraylist
        //if the bills HashMap is empty, then prints the following message. (JY)
        if (Data.billsID.isEmpty()){
            System.out.println("There are currently no bills registered!");
        }
        //loops over the keys in the bills Hashmap and prints the id as well as retrieves the value of that id, aka the cost and if paid. (JY)
        else {
            System.out.println("Id      cost        Paid");
            for (Billing billing : Data.getAllBillings()) {
                System.out.println(billing.toString());
            }
        }
    }

    /**
     * This function asks how many bills you would like to store, the id of the bill, the cost of the bill, and if the bill is paid or not.
     */
    private static void storeNewBill() {
        //These variables are used to store the inputted data.
        String confirm;
        boolean success = false;
        String id;
        String cost;
        boolean paid = false;
        //output message for store bills aswell as asking how many bills they want to store. (JY)
        System.out.println("Store Hospital Bills: ");
        System.out.println("How many bills would you like to store? ");
        int amount = scanner.nextInt();
        scanner.nextLine();
        //this while loop runs while there are still bills needed to be input
        while (amount != 0) {
            //the messages and their inputs, storing it in the corresponding variables and triming the white space from both sides of the input just in case. (JY)
            System.out.println("Enter the id of the patient you want to bill: ");
            id = scanner.nextLine().trim();
            System.out.println("Enter the amount to bill: ");
            cost = scanner.nextLine().trim();
            System.out.println("Is the bill paid [y/n]? ");
            //sets the input to lowercase for better user functionality. (JY)
            confirm = scanner.nextLine().trim().toLowerCase();
            //if the final input is "y" or "n", then the amount variable goes down by 1 and success is given true or false. This is so the while loop will eventually end
            //once all the bills wanting to be input are inputted. (JY)
            if (confirm.equals("y")) {
                paid = true;
                amount -= 1;
                System.out.println("Bills stored successfully.");
            } else if (confirm.equals("n")) {
                paid = false;
                amount -= 1;
                System.out.println("Bills stored successfully.");
                //if the input is not one of the options, then error message is displayed and goes back to the start of adding a bill. (JY)
            } else {
                System.out.println("Invalid input. Try again...");
            }
            int ID = parseInt(id);
            double AMOUNT = Double.parseDouble(cost);
            Data.storeNewBill(ID, AMOUNT, paid);

        }
    }

    /**
     *This function deals with managing appointments.(AM)
     */

    private static void menuAppointments() {
        //Make sure an option is choses from the menu
        while (true) {
            //Prints out different options and takes user input to decide which option.
            System.out.println("\nData.Appointment Management");
            System.out.println("1. Book Data.Appointment");
            System.out.println("2. View Data.Appointment");
            System.out.println("3. View Appointments");
            System.out.println("4. Cancel Data.Appointment");
            System.out.println("5. Back to Main Menu");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();
            //Based on the user input, the methods will be called, and if not in the option, it will ask the user the again
            switch (choice) {
                case 1 -> bookAppointment();
                case 2 -> viewAppointment();
                case 3 -> viewAppointments();
                case 4 -> cancelAppointment();
                case 5 ->{ return; }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    //Takes the user input in order to schedule an appointment and adds it to the HashMap.
    private static void bookAppointment() {
        System.out.print("Enter Patient Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Doctor ID: ");
        int doctorId = scanner.nextInt();
        scanner.nextLine();

// Check doctor exists
        if (!Data.doctorMap.containsKey(doctorId)) {
            System.out.println("Doctor ID not found.");
            return;
        }

        System.out.print("Enter Data.Appointment Date/Time: ");
        String datetime = scanner.nextLine();

// Check for time conflict
        for (Appointment appointment : Data.getAllAppointments()) {
            if (appointment.getDoctorId() == doctorId && appointment.getDateTime().equalsIgnoreCase(datetime)) {
                System.out.println("This doctor already has an appointment at this time.");
                return;
            }
        }

        Appointment appointment = new Appointment(Data.appointmentIdCounter, doctorId, name, datetime);
        Data.storeAppointment(appointment);
        System.out.println("Data.Appointment booked with ID: " + Data.appointmentIdCounter++);
        //The AppointmentIdCounter is increased to avoid appointments having the same Id.
    }
    private static void viewAppointment() {
        System.out.print("Enter Data.Appointment ID to view: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // clear newline just in case

        Appointment appointment = Data.getAppointment(id); // assumes you have this method

        if (appointment != null) {
            System.out.println("Data.Appointment Details:");
            System.out.println(appointment);
        } else {
            System.out.println("Data.Appointment with ID " + id + " not found.");
        }
    }


    //It outputs the all scheduled appointments
    private static void viewAppointments() {
        if (Data.getAllAppointments().isEmpty()) {
            System.out.println("No appointments found.");
            return;
        }
        for (Appointment appointment : Data.getAllAppointments()) {
            System.out.println(appointment);
        }
    }

    //Cancels an appointment by its unique ID.
    private static void cancelAppointment() {
        System.out.print("Enter Data.Appointment ID to cancel: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        if (Data.removeAppointment(id)) {
            System.out.println("Data.Appointment cancelled.");
        } else {
            System.out.println("Data.Appointment ID not found.");
        }
    }

    /**
     * This function displays the doctor schedule management menu and processes user input. (AM)
     */
    private static void menuDoctors() {
        //Similar to appointment function, it takes user input to call on the methods, so it loops till a choice is made from the options.
        while (true) {
            System.out.println("\nDoctor Schedules Management");
            System.out.println("1. Add Doctors");
            System.out.println("2. View Doctor");
            System.out.println("3. View Doctors");
            System.out.println("4. Remove Doctor");
            System.out.println("5. Back to Main Menu");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> addDoctor();
                case 2 -> viewDoctor();
                case 3 -> viewDoctors();
                case 4 -> removeDoctor();
                case 5 -> { return; }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    //Takes input of the doctor's details and assign it to the ID in a HashMap
    private static void addDoctor() {
        System.out.print("Enter Staff ID to register as Doctor: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Staff staff = Data.staffMap.get(id);
        if (staff == null) {
            System.out.println("Staff member not found.");
            return;
        }
        if (!staff.getRole().equalsIgnoreCase("Doctor")) {
            System.out.println("This staff member is not a doctor.");
            return;
        }
        if (Data.doctorMap.containsKey(id)) {
            System.out.println("Doctor already exists in the system.");
            return;
        }
        System.out.print("Enter specialization: ");
        String specialization = scanner.nextLine();

        Doctor doc = new Doctor(staff, specialization);
        Data.storeDoctor(doc);

        System.out.println("Doctor registered: " + doc);

    }

    private static void viewDoctor() {
        System.out.print("Enter Doctor ID to view: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Doctor doctor = Data.getDoctor(id);

        if (doctor != null) {
            System.out.println("Doctor Details:");
            System.out.println(doctor); // 🔥 This calls doctor.toString()
        } else {
            System.out.println("Doctor with ID " + id + " not found.");
        }
    }


    //Outputs all the doctors in the system, if they aren't any it tells the user.
    private static void viewDoctors() {
        if (Data.getAllDoctors().isEmpty()) {
            System.out.println("No doctors found.");
            return;
        }

        List<Doctor> doctors = new ArrayList<>(Data.getAllDoctors());
        Collections.sort(doctors); // uses compareTo() in Doctor.java

        for (Doctor d : doctors) {
            System.out.println(d);
        }

    }

    //Removes a doctor from the system by using their ID.
    private static void removeDoctor() {
        System.out.print("Enter Doctor ID to remove: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // consume leftover newline
        if (Data.removeDoctor(id)) {
            System.out.println("Doctor removed.");
        } else {
            System.out.println("Doctor not found.");
        }
    }
    private static void saveDetails() {
        Data.saveStaffToFile(staffSaveFile);
        Data.saveDoctorsToFile(doctorSaveFile);

    }

}