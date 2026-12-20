package mukonohospital;

public class MukonoHospital {

    public static void main(String[] args) {

        MedicalStaff doctor = new Doctor("DOC-101", "Cardiology", 40);
        MedicalStaff nurse = new Nurse("NUR-205", "Pediatrics", 36);
        MedicalStaff pharmacist = new Pharmacist("PHA-302", "Pharmacy", 40);
        MedicalStaff labTech = new LaboratoryTechnician("LAB-411", "Pathology", 38);

        MedicalStaff[] hospitalStaff = {doctor, nurse, pharmacist, labTech};

        System.out.println("--- Mukono Hospital Staff Management System ---\n");

        for (MedicalStaff staff : hospitalStaff) {
            staff.displayCommonInfo();
            staff.performMedicalDuties();
            System.out.println("---------------------------------------------");
        }
    }
}
//branch 3 commit 2