package Data;

public class Inventory {

    private String medicine;
    private int quantity;

    /**
     * Constructs an Inventory item with the specified medicine name and quantity.
     *
     * @param medicine The name of the medicine.
     * @param quantity The amount in stock.
     */
    public Inventory(String medicine, int quantity) {
        this.medicine = medicine;
        this.quantity = quantity;
    }
    public String getMedicine() {
        return medicine;
    }
    public int getQuantity() {
        return quantity;
    }

    // CSV file saving method
    public static void saveToCSV(List<Inventory> inventoryList, String filename) throws IOException {
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write("Medicine,Quantity\n");
            for (Inventory item : inventoryList) {
                writer.write(item.getMedicine() + "," + item.getQuantity() + "\n");
            }
        }
    }

    // CSV file loading method
    public static List<Inventory> loadFromCSV(String filename) throws IOException {
        List<Inventory> inventoryList = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            reader.readLine();  // Skip header
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                String medicine = data[0];
                int quantity = Integer.parseInt(data[1]);
                inventoryList.add(new Inventory(medicine, quantity));
            }
        }
        return inventoryList;
    }

    @Override
    public String toString() {
        return "Inventory{" +
                "medicine='" + medicine + '\'' +
                ", quantity=" + quantity +
                '}';
    }
}
