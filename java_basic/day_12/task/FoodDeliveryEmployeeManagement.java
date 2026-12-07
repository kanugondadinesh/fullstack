class DeliveryEmployee {

    int employeeId;

    String name;

    double baseSalary;

    DeliveryEmployee(int id, String n, double salary) {

        employeeId = id;

        name = n;

        baseSalary = salary;

    }

    double calculateSalary() {

        return baseSalary;

    }

    void displaySalaryReport() {

        System.out.println("ID: " + employeeId + " Name: " + name + " Total Salary: " + calculateSalary());

    }

}

class FullTimeDeliveryEmployee extends DeliveryEmployee {

    double allowance;

    FullTimeDeliveryEmployee(int id, String n, double salary, double allow) {

        super(id, n, salary);

        allowance = allow;

    }

    @Override

    double calculateSalary() {

        return baseSalary + allowance;

    }

    @Override

    void displaySalaryReport() {

        System.out.println("Full-Time -> ID: " + employeeId + " Name: " + name + " Base: " + baseSalary + " Allowance: " + allowance + " Total Salary: " + calculateSalary());

    }

}

class PartTimeDeliveryEmployee extends DeliveryEmployee {

    int deliveriesCompleted;

    double ratePerDelivery;

    PartTimeDeliveryEmployee(int id, String n, double salary, int deliveries, double rate) {

        super(id, n, salary);

        deliveriesCompleted = deliveries;

        ratePerDelivery = rate;

    }

    @Override

    double calculateSalary() {

        return baseSalary + (deliveriesCompleted * ratePerDelivery);

    }

    @Override

    void displaySalaryReport() {

        System.out.println("Part-Time -> ID: " + employeeId + " Name: " + name + " Base: " + baseSalary + " Deliveries: " + deliveriesCompleted + " Total Salary: " + calculateSalary());

    }

}

public class FoodDeliveryEmployeeManagement {

    public static void main(String[] args) {

        DeliveryEmployee e1 = new FullTimeDeliveryEmployee(101, "Dinesh", 15000, 3000);

        DeliveryEmployee e2 = new PartTimeDeliveryEmployee(102, "Arjun", 5000, 80, 50);

        e1.displaySalaryReport();

        e2.displaySalaryReport();

    }

}

