public class Appointment {
    private final Patient patient;
    private final Doctor doctor;
    private final AppointmentDetails details;

    public Appointment(Patient patient, Doctor doctor, String date, String time, String room) {
        if (patient == null || doctor == null) {
            throw new IllegalArgumentException("Patient and Doctor references must not be null.");
        }
        this.patient = patient;
        this.doctor = doctor;
        this.details = new AppointmentDetails(date, time, room);
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public AppointmentDetails getDetails() {
        return details;
    }

    public void displayInfo() {
        System.out.println("Appointment:");
        System.out.println("  Patient: " + patient.formatPersonSummary() + " | Diagnosis: " + patient.getDiagnosis());
        System.out.println("  Doctor:  " + doctor.formatPersonSummary() + " | Specialization: " + doctor.getSpecialization());
        System.out.println("  Details: " + details);
    }

    @Override
    public String toString() {
        return "Appointment{patient=" + patient.formatPersonSummary()
                + ", doctor=" + doctor.formatPersonSummary()
                + " (" + doctor.getSpecialization() + ")"
                + ", details=" + details + "}";
    }
}