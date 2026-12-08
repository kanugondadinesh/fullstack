import java.util.*;

class Person {

    private int id;

    private String name;

    public Person(int id, String name) {

        this.id = id;

        this.name = name;

    }

    public int getId() { return id; }

    public String getName() { return name; }

}

class Doctor extends Person {

    private String specialization;

    private List<String> bookedSlots = new ArrayList<>();

    public Doctor(int id, String name, String specialization) {

        super(id, name);

        this.specialization = specialization;

    }

    public String getSpecialization() { return specialization; }

    public boolean bookSlot(String dateSlot) {

        if (bookedSlots.contains(dateSlot)) return false;

        bookedSlots.add(dateSlot);

        return true;

    }

}

class Patient extends Person {

    private String ailment;

    public Patient(int id, String name, String ailment) {

        super(id, name);

        this.ailment = ailment;

    }

    public String getAilment() { return ailment; }

}

class Appointment {

    private int appointmentId;

    private Doctor doctor;

    private Patient patient;

    private String date;

    private double consultationFee;

    private boolean isBooked;

    public Appointment(int appointmentId, Doctor doctor, Patient patient, String date, double consultationFee) {

        this.appointmentId = appointmentId;

        this.doctor = doctor;

        this.patient = patient;

        this.date = date;

        this.consultationFee = consultationFee;

        if (doctor.bookSlot(date)) {

            this.isBooked = true;

            System.out.println("Appointment #" + appointmentId + " booked for " + patient.getName() + " with Dr. " + doctor.getName() + " on " + date + ".");

        } else {

            this.isBooked = false;

            System.out.println("Slot Unavailable: Dr. " + doctor.getName() + " is already booked on " + date + " (Patient: " + patient.getName() + ").");

        }

    }

    public void displayDetails() {

        if (!isBooked) {

            System.out.println("Appointment #" + appointmentId + " | Status: Not Booked (Slot Unavailable)");

            return;

        }

        System.out.println("Appointment #" + appointmentId + " | Date: " + date + " | Doctor: Dr. " + doctor.getName() + " (" + doctor.getSpecialization() + ") | Patient: " + patient.getName() + " (" + patient.getAilment() + ") | Fee: " + consultationFee);

    }

}

public class HospitalManagementSystem1 {

    public static void main(String[] args) {

        Doctor d1 = new Doctor(1, "Sharma", "Cardiology");

        Doctor d2 = new Doctor(2, "Priya", "Dermatology");

        Patient p1 = new Patient(101, "Dinesh", "Chest Pain");

        Patient p2 = new Patient(102, "Arjun", "Checkup");

        Patient p3 = new Patient(103, "Kiran", "Skin Allergy");

        Appointment a1 = new Appointment(501, d1, p1, "2026-12-10 10:00 AM", 800);

        Appointment a2 = new Appointment(502, d1, p2, "2026-12-10 10:00 AM", 800);

        Appointment a3 = new Appointment(503, d2, p3, "2026-12-10 11:00 AM", 500);

        System.out.println("--- Appointment Details ---");

        a1.displayDetails();

        a2.displayDetails();

        a3.displayDetails();

    }

}