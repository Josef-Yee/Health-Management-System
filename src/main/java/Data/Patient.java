package Data;

public class Patient {

    private String name;
    private String address;
    private String phoneNumber;
    private String gender;
    private String diagnosis;
    private int age;
    private int id;

    public Patient(String name, int age, String gender, String address, String phoneNumber, String diagnosis, int id) {
        this.name = name;
        this.address = address;
        this.gender = gender;
        this.age = age;
        this.phoneNumber = phoneNumber;
        this.diagnosis = diagnosis;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getGender() {
        return gender;
    }

    public int getAge() {
        return age;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public int getId() {
        return id;
    }
    public String getDiagnosis() {
        return diagnosis;
    }


    @Override
    public String toString() {
        return "Patient ID: " + id +
                ", Name: " + name +
                ", Age: " + age +
                ", Gender: " + gender +
                ", Address: " + address +
                ", Phone: " + phoneNumber +
                ", Diagnosis: " + diagnosis;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Patient patient)) return false;
        return id == patient.id;
    }
}
