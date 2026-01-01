public class Doctor extends Person {

    private int doctorID;
    private String department;

    public Doctor(int personID, String name, int age, String gender,
                  String address, String contactDetails,
                  int doctorID, String department) {

        super(personID, name, age, gender, address, contactDetails);
        this.doctorID = doctorID;
        this.department = department;
    }

    public void seePatientDetails(Patient patient) {
        patient.viewPersonalDetails();
    }

    public void prescribeTreatment() {
        System.out.println("Treatment prescribed by doctor.");
    }
}
