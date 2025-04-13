package Data;

;

public class Appointment {
    private final int appointmentId;
    private final int doctorId;
    private final String patientName;
    private final String dateTime;

    public Appointment(int appointmentId, int doctorId, String patientName, String dateTime) {
        this.appointmentId = appointmentId;
        this.doctorId = doctorId;
        this.patientName = patientName;
        this.dateTime = dateTime;
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public String getPatientName() {
        return patientName;
    }

    public String getDateTime() {
        return dateTime;
    }

    @Override
    public String toString() {
        return "Data.Appointment ID: " + appointmentId +
                ", Patient: " + patientName +
                ", Doctor ID: " + doctorId +
                ", Date/Time: " + dateTime;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Appointment a)) return false;
        return appointmentId == a.appointmentId;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(appointmentId);
    }
}