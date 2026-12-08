abstract class Attendance {

    int employeeId;

    String name;

    Attendance(int id, String n) {

        employeeId = id;

        name = n;

    }

    abstract double calculateWorkingHours();

    void displayAttendance() {

        System.out.println("ID: " + employeeId + " Name: " + name + " Working Hours: " + calculateWorkingHours());

    }

}

class OfficeAttendance extends Attendance {

    double totalHours;

    double breakHours;

    OfficeAttendance(int id, String n, double total, double brk) {

        super(id, n);

        totalHours = total;

        breakHours = brk;

    }

    @Override

    double calculateWorkingHours() {

        return totalHours - breakHours;

    }

}

class RemoteAttendance extends Attendance {

    int tasksCompleted;

    double hoursPerTask;

    RemoteAttendance(int id, String n, int tasks, double hours) {

        super(id, n);

        tasksCompleted = tasks;

        hoursPerTask = hours;

    }

    @Override

    double calculateWorkingHours() {

        return tasksCompleted * hoursPerTask;

    }

}

public class EmployeeAttendanceSystem {

    public static void main(String[] args) {

        Attendance a1 = new OfficeAttendance(101, "Dinesh", 9.0, 1.0);

        Attendance a2 = new RemoteAttendance(102, "Arjun", 5, 1.5);

        a1.displayAttendance();

        a2.displayAttendance();

    }

}

