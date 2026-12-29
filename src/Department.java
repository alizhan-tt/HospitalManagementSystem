public class Department {
    private final String name;
    private final Doctor[] doctors;
    private int doctorCount;

    public Department(String name, int capacity) {
        this.name = (name != null && !name.isBlank()) ? name.trim() : "General";
        int safeCapacity = Math.max(1, capacity);
        this.doctors = new Doctor[safeCapacity];
        this.doctorCount = 0;
    }

    public String getName() {
        return name;
    }

    public boolean addDoctor(Doctor doctor) {
        if (doctor == null || doctorCount >= doctors.length) {
            return false;
        }
        for (int i = 0; i < doctorCount; i++) {
            if (doctors[i] == doctor) {
                return false;
            }
        }
        doctors[doctorCount++] = doctor;
        return true;
    }

    public void displayInfo() {
        System.out.println("Department: " + name + " (" + doctorCount + " doctors)");
        for (int i = 0; i < doctorCount; i++) {
            System.out.println("  - " + doctors[i]);
        }
    }

    @Override
    public String toString() {
        return "Department{name='" + name + "', doctorsCount=" + doctorCount + "}";
    }
}