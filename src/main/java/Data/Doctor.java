package Data;

public class Doctor extends Staff {
    private String specialization;

    public Doctor(Staff staff, String specialization) {
        super( staff.getName(), "Doctor", staff.getId()); // override role as "Doctor"
        this.specialization = specialization;
    }

    public String getSpecialization() {
        return specialization;
    }


    @Override
    public String toString() {
        return "Doctor ID: " + getId() +
                ", Name: " + getName() +
                ", Specialization: " + specialization;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Doctor doctor)) return false;
        return this.getId() == doctor.getId();
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(getId());
    }

}
