package Data;

public class Billing {

    private boolean paid;
    private int id;
    private double cost;

    public Billing(int id, double cost, boolean paid) {
        this.id = id;
        this.cost = cost;
        this.paid = paid;
    }

    public double getCost() {
        return cost;
    }

    public boolean billPaid() {
        return paid;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return id + "\t\t" + cost + "\t\t" + paid;
    }
}
