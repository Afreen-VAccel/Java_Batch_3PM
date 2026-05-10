class Appointment {

    void bookAppointment(String patientName) {
        System.out.println("General Doctor Appointment Booked");
        System.out.println("Patient: " + patientName);
    }

    void bookAppointment(String patientName, String specialist) {
        System.out.println("Specialist Appointment Booked");
        System.out.println("Patient: " + patientName);
        System.out.println("Specialist: " + specialist);
    }

    void bookAppointment(String patientName, String doctorName, boolean video) {
        System.out.println("Video Consultation Booked");
        System.out.println("Patient: " + patientName);
        System.out.println("Doctor: " + doctorName);
    }

    public static void main(String[] args) {

        Appointment a = new Appointment();

        a.bookAppointment("Ravi");

        a.bookAppointment("Arun", "Cardiologist");

        a.bookAppointment("Priya", "Dr.Smith", true);
    }
}