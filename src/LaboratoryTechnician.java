package mukonohospital;

public class LaboratoryTechnician extends MedicalStaff {

    public LaboratoryTechnician(String employeeID, String department, int workingHours) {
        super(employeeID, department, workingHours);
    }

    @Override
    public void performMedicalDuties() {
        System.out.println("Duties: Collecting samples, performing lab tests, and analyzing medical results.");
    }
}
//branch 5 commit 2