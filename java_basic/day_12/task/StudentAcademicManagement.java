class Student {

    int studentId;

    String name;

    String department;

    int m1, m2, m3;

    Student(int id, String n, String dept, int s1, int s2, int s3) {

        studentId = id;

        name = n;

        department = dept;

        m1 = s1;

        m2 = s2;

        m3 = s3;

    }

    void displayResult() {

        int total = m1 + m2 + m3;

        double percentage = total / 3.0;

        String status;

        if (m1 >= 35 && m2 >= 35 && m3 >= 35) {

            status = "Pass";

        } else {

            status = "Fail";

        }

        System.out.println("ID: " + studentId + " Name: " + name + " Dept: " + department + " Total: " + total + " Percentage: " + percentage + " Result: " + status);

    }

}

public class StudentAcademicManagement {

    public static void main(String[] args) {

        Student s1 = new Student(101, "Dinesh", "CSE", 85, 90, 80);

        Student s2 = new Student(102, "Arjun", "ECE", 60, 30, 70);

        s1.displayResult();

        s2.displayResult();

    }

}