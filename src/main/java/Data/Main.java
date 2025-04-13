package Data;

import java.io.File;

public class Main {
    public static void main(String[] args) {
        File staffFile = new File(args[0]);
        File doctorFile = new File(args[1]);


        System.out.println("📂 Loading data from file...");

        Data.loadStaffFromFile(staffFile);
        Data.loadDoctorsFromFile(doctorFile);

        Menu.menuPrint(staffFile, doctorFile);
    }
}
