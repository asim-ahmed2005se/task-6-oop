package mukonohospital;

public class Doctor extends MedicalStaff {

    public Doctor(String employeeID, String department, int workingHours) {
        super(employeeID, department, workingHours);
    }

    @Override
    public void performMedicalDuties() {
        System.out.println("Duties: Diagnosing patients, performing surgeries, and prescribing medications.");
    }
}
//branch 4 commit 1