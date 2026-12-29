public class Patient extends Person implements Billable {
    private String diagnosis;
    private double outstandingBalance;

    public Patient() {
        super();
        this.diagnosis = "Not assigned";
        this.outstandingBalance = 0.0;
    }

    public Patient(String name, int age, String diagnosis, double outstandingBalance) {
        super(name, age);
        this.diagnosis = isValidText(diagnosis) ? diagnosis.trim() : "Not assigned";
        this.outstandingBalance = isFiniteNonNegative(outstandingBalance) ? outstandingBalance : 0.0;
    }

    private boolean isValidText(String value) {
        return value != null && !value.isBlank();
    }

    private boolean isFiniteNonNegative(double value) {
        return Double.isFinite(value) && value >= 0.0;
    }

    private boolean isFinitePositive(double value) {
        return Double.isFinite(value) && value > 0.0;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public boolean setDiagnosis(String diagnosis) {
        if (!isValidText(diagnosis)) {
            return false;
        }
        this.diagnosis = diagnosis.trim();
        return true;
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    public boolean addCharge(double amount) {
        if (!isFinitePositive(amount)) {
            return false;
        }
        double updated = this.outstandingBalance + amount;
        if (!Double.isFinite(updated)) {
            return false;
        }
        this.outstandingBalance = updated;
        return true;
    }

    public boolean payBill(double amount) {
        if (!isFinitePositive(amount) || amount > this.outstandingBalance) {
            return false;
        }
        double updated = this.outstandingBalance - amount;
        if (!isFiniteNonNegative(updated)) {
            return false;
        }
        this.outstandingBalance = updated;
        return true;
    }

    @Override
    public void displayInfo() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Patient{id=" + id
                + ", name='" + getName() + "'"
                + ", age=" + getAge()
                + ", diagnosis='" + diagnosis + "'"
                + ", outstandingBalance=" + outstandingBalance + "}";
    }
}