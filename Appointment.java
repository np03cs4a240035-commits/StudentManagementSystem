public class Appointment {

    private int appointmentID;
    private String appointmentDate;
    private String appointmentTime;

    public Appointment(int appointmentID, String appointmentDate, String appointmentTime) {
        this.appointmentID = appointmentID;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
    }

    public void viewAppointmentDetails() {
        System.out.println("Appointment ID: " + appointmentID);
        System.out.println("Date: " + appointmentDate);
        System.out.println("Time: " + appointmentTime);
    }
}
