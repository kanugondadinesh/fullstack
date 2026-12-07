class Employee {

    int employeeId;

    String name;

    String department;

    Employee(int id, String n, String dept) {

        employeeId = id;

        name = n;

        department = dept;

    }

}

class TeachingStaff extends Employee {

    String subject;

    int teachingHours;

    TeachingStaff(int id, String n, String dept, String sub, int hours) {

        super(id, n, dept);

        subject = sub;

        teachingHours = hours;

    }

    double calculateSalary() {

        return teachingHours * 1000;

    }

    void displayDetails() {

        System.out.println("ID: " + employeeId + " Name: " + name + " Dept: " + department + " Subject: " + subject + " Teaching Hours: " + teachingHours + " Salary: " + calculateSalary());

    }

}

class NonTeachingStaff extends Employee {

    String jobRole;

    int workingHours;

    NonTeachingStaff(int id, String n, String dept, String role, int hours) {

        super(id, n, dept);

        jobRole = role;

        workingHours = hours;

    }

    double calculateSalary() {

        return workingHours * 500;

    }

    void displayDetails() {

        System.out.println("ID: " + employeeId + " Name: " + name + " Dept: " + department + " Role: " + jobRole + " Working Hours: " + workingHours + " Salary: " + calculateSalary());

    }

}

public class CollegeEmployeeManagement {

    public static void main(String[] args) {

        TeachingStaff t1 = new TeachingStaff(101, "Dinesh", "CSE", "Java", 40);

        NonTeachingStaff nt1 = new NonTeachingStaff(102, "Arjun", "Admin", "Clerk", 45);

        t1.displayDetails();

        nt1.displayDetails();

    }

}