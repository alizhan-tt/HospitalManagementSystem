import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Patient[] patients = new Patient[3];
        patients[0] = new Patient();
        patients[0].setName("Amina Omar");
        patients[0].setAge(29);
        patients[0].setDiagnosis("Migraine");
        patients[0].addCharge(5000.0);

        patients[1] = new Patient("Daniyar K.", 44, "Hypertension", 240.0);
        patients[2] = new Patient("Elena Rostova", 19, "Sprained ankle", 75.0);

        Doctor[] doctors = new Doctor[3];
        doctors[0] = new Doctor();
        doctors[0].setName("Dr. Timur N.");
        doctors[0].setAge(51);
        doctors[0].setSpecialization("Neurology");
        doctors[0].setSalary(195000.0);

        doctors[1] = new Doctor("Dr. Sara Chen", 39, "Cardiology", 220000.0);
        doctors[2] = new Doctor("Dr. Mark Vance", 46, "Orthopedics", 205000.0);

        Department[] departments = new Department[2];
        departments[0] = new Department("Neurology & Cardiology", 5);
        departments[0].addDoctor(doctors[0]);
        departments[0].addDoctor(doctors[1]);

        departments[1] = new Department("Orthopedics", 5);
        departments[1].addDoctor(doctors[2]);

        Appointment[] appointments = new Appointment[3];
        appointments[0] = new Appointment(patients[0], doctors[0], "2026-12-30", "10:00", "Room 101");
        appointments[1] = new Appointment(patients[1], doctors[1], "2026-12-30", "11:30", "Room 204");
        appointments[2] = new Appointment(patients[2], doctors[2], "2026-12-31", "09:15", "Room 302");

        // Step 9: Polymorphic Person[] array calling displayInfo()
        Person[] people = new Person[patients.length + doctors.length];
        int idx = 0;
        for (Patient p : patients) {
            people[idx++] = p;
        }
        for (Doctor d : doctors) {
            people[idx++] = d;
        }

        System.out.println("=== Polymorphic Person Directory ===");
        for (Person person : people) {
            person.displayInfo();
        }

        // Step 7 reference-sharing check
        System.out.println("\n=== Specialization Update Check ===");
        doctors[0].setSpecialization("Neuro-Oncology");
        appointments[0].displayInfo();

        // Step 8: Console menu
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt(scanner, "Select an option: ");

            switch (choice) {
                case 1 -> displayPatients(patients);
                case 2 -> displayDoctors(doctors);
                case 3 -> displayDepartments(departments);
                case 4 -> displayAppointments(appointments);
                case 5 -> findPersonById(people, scanner);
                case 6 -> addPatientCharge(patients, scanner);
                case 7 -> payPatientBill(patients, scanner);
                case 8 -> updateDoctorSpecialization(doctors, scanner);
                case 0 -> {
                    System.out.println("Exiting Hospital Management System. Goodbye!");
                    running = false;
                }
                default -> System.out.println("Error: Invalid menu option. Please choose 0-8.");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n--- Hospital Management Menu ---");
        System.out.println("1 - Display all patients");
        System.out.println("2 - Display all doctors");
        System.out.println("3 - Display departments and their doctors");
        System.out.println("4 - Display appointments and their details");
        System.out.println("5 - Find a person by ID");
        System.out.println("6 - Add a patient charge");
        System.out.println("7 - Pay a patient bill");
        System.out.println("8 - Update a doctor's specialization");
        System.out.println("0 - Exit");
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                scanner.nextLine(); // consume newline
                return value;
            }
            System.out.println("Error: Please enter a valid whole number.");
            scanner.nextLine(); // clear invalid token
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                double value = scanner.nextDouble();
                scanner.nextLine(); // consume newline
                return value;
            }
            System.out.println("Error: Please enter a valid number.");
            scanner.nextLine(); // clear invalid token
        }
    }

    private static void displayPatients(Patient[] patients) {
        System.out.println("\n=== Patients ===");
        for (Patient p : patients) {
            p.displayInfo();
        }
    }

    private static void displayDoctors(Doctor[] doctors) {
        System.out.println("\n=== Doctors ===");
        for (Doctor d : doctors) {
            d.displayInfo();
        }
    }

    private static void displayDepartments(Department[] departments) {
        System.out.println("\n=== Departments ===");
        for (Department dept : departments) {
            dept.displayInfo();
        }
    }

    private static void displayAppointments(Appointment[] appointments) {
        System.out.println("\n=== Appointments ===");
        for (Appointment appt : appointments) {
            appt.displayInfo();
        }
    }

    private static Person findPersonById(Person[] people, int id) {
        for (Person person : people) {
            if (person.getId() == id) {
                return person;
            }
        }
        return null;
    }

    private static void findPersonById(Person[] people, Scanner scanner) {
        int id = readInt(scanner, "Enter person ID: ");
        Person found = findPersonById(people, id);
        if (found == null) {
            System.out.println("Error: No person found with ID " + id + ".");
        } else {
            System.out.println("Found:");
            found.displayInfo();
        }
    }

    private static Patient findPatientById(Patient[] patients, int id) {
        for (Patient p : patients) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    private static Doctor findDoctorById(Doctor[] doctors, int id) {
        for (Doctor d : doctors) {
            if (d.getId() == id) {
                return d;
            }
        }
        return null;
    }

    private static void addPatientCharge(Patient[] patients, Scanner scanner) {
        int id = readInt(scanner, "Enter patient ID: ");
        Patient patient = findPatientById(patients, id);
        if (patient == null) {
            System.out.println("Error: Patient with ID " + id + " not found.");
            return;
        }
        double amount = readDouble(scanner, "Enter charge amount: ");
        if (patient.addCharge(amount)) {
            System.out.println("Success: Charge added. New balance: " + patient.getOutstandingBalance());
        } else {
            System.out.println("Error: Invalid charge amount. Balance remains: " + patient.getOutstandingBalance());
        }
    }

    private static void payPatientBill(Patient[] patients, Scanner scanner) {
        int id = readInt(scanner, "Enter patient ID: ");
        Patient patient = findPatientById(patients, id);
        if (patient == null) {
            System.out.println("Error: Patient with ID " + id + " not found.");
            return;
        }
        double amount = readDouble(scanner, "Enter payment amount: ");
        if (patient.payBill(amount)) {
            System.out.println("Success: Payment applied. New balance: " + patient.getOutstandingBalance());
        } else {
            System.out.println("Error: Invalid payment or exceeds balance. Balance remains: " + patient.getOutstandingBalance());
        }
    }

    private static void updateDoctorSpecialization(Doctor[] doctors, Scanner scanner) {
        int id = readInt(scanner, "Enter doctor ID: ");
        Doctor doctor = findDoctorById(doctors, id);
        if (doctor == null) {
            System.out.println("Error: Doctor with ID " + id + " not found.");
            return;
        }
        System.out.print("Enter new specialization: ");
        String spec = scanner.nextLine();
        if (doctor.setSpecialization(spec)) {
            System.out.println("Success: Specialization updated to " + doctor.getSpecialization() + ".");
        } else {
            System.out.println("Error: Specialization cannot be blank. Unchanged: " + doctor.getSpecialization());
        }
    }
}