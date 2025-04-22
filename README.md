Josef Yee, Anneth Maziku, Revathi Mudimela
josef.yee@ucalgary.ca, anneth.maziku@ucalgary.ca, revathi.mudimela@ucalgary.ca
CPSC 233 Final Project

Our Final Project is a Hospital Management System.

When you load into the interface, you will see a menu bar with the options File and Help.
You will also see 6 different buttons to select which type of information you want to interact with.
Below that is a display area to output information and below that is to display the status of interactions

File:

    When selecting file, you will get a drop down menu of options
        Load- You can select a csv file to load in the information stored inside of it
        Save- Save all changes into an existing file
        Save As- Saves all changes in a copy of the file allowing you to rename or put the file in a different location
        Exit- Exits out of the program
    
Help:
    
    About- Displays the authors of the project and their emails

Pharmacy Inventory:
    
    When you press this button, you will be greeted with a different interface
    On the Left side of your screen, you will see 3 interactive buttons.
    Add Medicine, Remove Medicine, and View All
    In the middle, you will see two text boxes to input information into.
        Add Medicine: When both text boxes have information inputted, you will be able to click this button and add the medicine
        Remove Medicine: Input the name of the medicine you want to remove in the first text box. After a name is entered and the button is pressed, it will remove the medicine
        View All: Can be clicked at anytime and will display all medicine in the display area
    There are also buttons below the text boxes
        Update Quantity: If you insert the name of an already existing medicine and choose a different quantity, pressing this button will update the quantity to the new one
        Clear Fields: Erases any text you put into the text boxes
        Load Medicine: Puts the corresponding quantity of the medicine input into the text box.
Patients:
    
    All the functions are the same as the inventory, just with more text boxes for input

Doctors:

    Before you can add a doctor, you must add it into the Hospital Staff.
    Once you add a doctor from hospital staff, you can assign the doctor with a new specification or update a pre existing one
    All the functions are the same as the previous ones

Manage Appointments:
        
    Same functions as the previous ones.

Billing:
    
    When Clicking on billing you'll be given 3 buttons to press.
        Add Bill: When pressed, a new interface will appear. There will be two text boxes and a selection button to toggle wether the bill is paid or not. When add bill is pressed, it will create a new bill if the text boxes have input.
            pressing back returns you to the original billing buttons
        View Bills: When pressed, you are given the options to either view a specific bill, or to view all the bills.
        Remove Bills: When pressed, you can input the bill id that you want to remove. Once that is done, you can press Remove Bill.

Hospital Staff:

    Function are the same as the others besides billing.

How to run the program (.jar file):

    After packaging your project as `finalprojectgui.jar`, you can run the application from the command line using the following command.

```bash
java --module-path "C:\Program Files\Java\javafx-sdk-23.0.2\lib" --add-modules javafx.controls,javafx.fxml -jar finalprojectgui.jar
  
NOTE: Replace the module path with the correct path to the lib folder of your JavaFX SDK.
    