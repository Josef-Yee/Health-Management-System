/**
 * Main.java
 *
 * Entry point for the Hospital Management System (console-based version).
 *
 * This class checks for a CSV file argument provided at launch.
 * If found, it loads all data from the file into memory using the Data class.
 * It then launches the text-based menu interface.
 *
 * If no file is provided, the program still runs with an empty data set.
 *
 * Package: Data
 *
 * Author(s): Josef Yee, Anneth Maziku, Revathi Mudimela
 * Course: CPSC 233 – Final Project
 */


package Data;

import java.io.File;

public class Main {
    public static void main(String[] args) {

        File file = null;

        if (args.length > 0) {

         File File = new File(args[0]);
         System.out.println("📂 Loading data from file...");

         Data.loadEverythingFromCSV(File);
         Menu.menuPrint(File);

        }
        Menu.menuPrint(file);

    }
}
