package mukonohospital;

public class Nurse extends MedicalStaff {

    public Nurse(String employeeID, String department, int workingHours) {
        super(employeeID, department, workingHours);
    }

    @Override
    public void performMedicalDuties() {
        System.out.println("Duties: Monitoring patient vitals, administering treatments, and assisting doctors.");
    }
}
//branch 5 commit 2