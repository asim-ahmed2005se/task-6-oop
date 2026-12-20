package mukonohospital;

public class Pharmacist extends MedicalStaff {

    public Pharmacist(String employeeID, String department, int workingHours) {
        super(employeeID, department, workingHours);
    }

    @Override
    public void performMedicalDuties() {
        System.out.println("Duties: Dispensing medications, verifying prescriptions, and advising patients on drug usage.");
    }
}
//branch 2 commit 1