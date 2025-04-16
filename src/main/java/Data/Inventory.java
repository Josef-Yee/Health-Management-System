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

    /**
     * Converts the inventory item to a readable string.
     */
    @Override
    public String toString() {
        return "Inventory{" +
                "medicine='" + medicine + '\'' +
                ", quantity=" + quantity +
                '}';
    }
}
