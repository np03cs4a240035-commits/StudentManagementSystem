public class HospitalMain {

    public static void main(String[] args) {

        Patient p1 = new Patient(
                1,
                "Bulbul",
                20,
                "Female",
                "Kathmandu",
                "9812345678",
                101
        );

        Doctor d1 = new Doctor(
                2,
                "Dr. Ram",
                45,
                "Male",
                "Kathmandu",
                "9800000000",
                201,
                "Cardiology"
        );

        p1.bookAppointment();
        d1.seePatientDetails(p1);
        d1.prescribeTreatment();

        Appointment a1 = new Appointment(301, "2025-01-10", "10:30 AM");
        a1.viewAppointmentDetails();

        Treatment t1 = new Treatment(401, "Medicine", "Paracetamol");
        t1.viewTreatmentDetails();
    }
}
