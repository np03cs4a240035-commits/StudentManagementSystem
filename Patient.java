public class Patient extends Person {

    private int patientID;

    public Patient(int personID, String name, int age, String gender,
                   String address, String contactDetails, int patientID) {

        super(personID, name, age, gender, address, contactDetails);
        this.patientID = patientID;
    }

    public void bookAppointment() {
        System.out.println("Appointment booked for patient ID: " + patientID);
    }
}
