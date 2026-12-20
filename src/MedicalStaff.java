package mukonohospital;

public abstract class MedicalStaff {

    protected String employeeID;
    protected String department;
    protected int workingHours;

    public MedicalStaff(String employeeID, String department, int workingHours) {
        this.employeeID = employeeID;
        this.department = department;
        this.workingHours = workingHours;
    }

    public void displayCommonInfo() {
        System.out.println("Employee ID: " + employeeID);
        System.out.println("Department: " + department);
        System.out.println("Working Hours: " + workingHours + " hours/week");
    }

    public abstract void performMedicalDuties();
}
//branch 5 commit 2