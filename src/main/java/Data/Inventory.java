package Data;

import java.util.Objects;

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

    /**
     * Converts the inventory item to a readable string.
     */
    @Override
    public String toString() {
        return "Medicine: " + medicine +
                ", Quantity: " + quantity;
    }

    /**
     * Checks equality based on the medicine name.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Inventory inventory)) return false;
        return medicine.equalsIgnoreCase(inventory.medicine);
    }

    /**
     * Generates hash code based on medicine name.
     */
    @Override
    public int hashCode() {
        return Objects.hash(medicine.toLowerCase());
    }

    /**
     * Returns CSV representation of inventory for saving.
     */
    public String toCSV() {
        return medicine + "," + quantity;
    }

    /**
     * Loads an Inventory item from CSV line.
     */
    public static Inventory fromCSV(String csvLine) {
        String[] parts = csvLine.split(",");
        if (parts.length != 2) throw new IllegalArgumentException("Invalid CSV format for Inventory.");
        return new Inventory(parts[0], Integer.parseInt(parts[1]));
    }
}
