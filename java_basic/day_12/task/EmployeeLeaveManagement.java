abstract class LeaveManagement {

    int employeeId;

    String name;

    int leavesTaken;

    LeaveManagement(int id, String n, int taken) {

        employeeId = id;

        name = n;

        leavesTaken = taken;

    }

    abstract int calculateLeaveBalance();

    void displayLeaveDetails() {

        System.out.println("ID: " + employeeId + " Name: " + name + " Leaves Taken: " + leavesTaken + " Remaining Leave Balance: " + calculateLeaveBalance());

    }

}

class PermanentEmployee extends LeaveManagement {

    int annualLeaves = 24;

    PermanentEmployee(int id, String n, int taken) {

        super(id, n, taken);

    }

    @Override

    int calculateLeaveBalance() {

        return annualLeaves - leavesTaken;

    }

}

class ContractEmployee extends LeaveManagement {

    int annualLeaves = 12;

    ContractEmployee(int id, String n, int taken) {

        super(id, n, taken);

    }

    @Override

    int calculateLeaveBalance() {

        return annualLeaves - leavesTaken;

    }

}

public class EmployeeLeaveManagement {

    public static void main(String[] args) {

        LeaveManagement e1 = new PermanentEmployee(101, "Dinesh", 5);

        LeaveManagement e2 = new ContractEmployee(102, "Arjun", 4);

        e1.displayLeaveDetails();

        e2.displayLeaveDetails();

    }

}

