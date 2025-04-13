package Data;

public class Inventory {

    private String medicine;
    private int quantity;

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

    @Override
    public String toString() {
        return "Inventory{" +
                "medicine='" + medicine + '\'' +
                ", quantity=" + quantity +
                '}';
    }
}
