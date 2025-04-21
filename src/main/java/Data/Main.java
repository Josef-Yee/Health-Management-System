package Data;

import java.io.File;

public class Main {
    public static void main(String[] args) {

        File File = new File(args[0]);
        System.out.println("📂 Loading data from file...");

        Data.loadEverythingFromCSV(File);

        Menu.menuPrint(File);
    }
}
