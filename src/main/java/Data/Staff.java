package Data;


public class Staff implements Comparable<Staff> {

    private String name, role;
    private int id;

    public Staff(String name, String specialization, int id) {
        this.name = name;
        this.role = specialization;
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public String getRole() {
        return role;
    }
    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Staff{" +
                "name='" + name + '\'' +
                ", role='" + role + '\'' +
                ", id=" + id +
                '}';
    }

    //Organizes the list based on roles then the names alphabetical order.
    @Override
    public int compareTo(Staff other) {
        int roleCompare = this.getRole().compareToIgnoreCase(other.getRole());
        if (roleCompare != 0) return roleCompare;

        return this.getName().compareToIgnoreCase(other.getName());
    }

}
