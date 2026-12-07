class Patient {

    private int patientId;

    private String name;

    private int age;

    private String disease;

    private double consultationFee;

    public int getPatientId() {

        return patientId;

    }

    public void setPatientId(int patientId) {

        this.patientId = patientId;

    }

    public String getName() {

        return name;

    }

    public void setName(String name) {

        this.name = name;

    }

    public int getAge() {

        return age;

    }

    public void setAge(int age) {

        if (age > 0 && age <= 120) {

            this.age = age;

        } else {

            System.out.println("Invalid age");

        }

    }

    public String getDisease() {

        return disease;

    }

    public void setDisease(String disease) {

        this.disease = disease;

    }

    public double getConsultationFee() {

        return consultationFee;

    }

    public void setConsultationFee(double consultationFee) {

        if (consultationFee >= 0) {

            this.consultationFee = consultationFee;

        } else {

            System.out.println("Invalid consultation fee");

        }

    }

    void displayPatientInfo() {

        System.out.println("ID: " + patientId + " Name: " + name + " Age: " + age + " Disease: " + disease + " Fee: " + consultationFee);

    }

}

public class HospitalPatientRecords {

    public static void main(String[] args) {

        Patient p1 = new Patient();

        p1.setPatientId(101);

        p1.setName("Dinesh");

        p1.setAge(20);

        p1.setDisease("Fever");

        p1.setConsultationFee(500);

        p1.displayPatientInfo();

        Patient p2 = new Patient();

        p2.setPatientId(102);

        p2.setName("Arjun");

        p2.setAge(-5);

        p2.setAge(30);

        p2.setDisease("Cold");

        p2.setConsultationFee(-100);

        p2.setConsultationFee(300);

        p2.displayPatientInfo();

    }

}