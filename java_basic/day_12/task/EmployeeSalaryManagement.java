class Employee {

    int employeeId;

    String name;

    double basicSalary;

    String department;

    Employee(int id, String n, double basic, String dept) {

        employeeId = id;

        name = n;

        basicSalary = basic;

        department = dept;

    }

    void displaySalaryReport() {

        double hra = basicSalary * 0.20;

        double da = basicSalary * 0.10;

        double grossSalary = basicSalary + hra + da;

        double deductions = basicSalary * 0.08;

        double netSalary = grossSalary - deductions;

        System.out.println("ID: " + employeeId + " Name: " + name + " Dept: " + department + " Basic: " + basicSalary + " HRA: " + hra + " DA: " + da + " Gross: " + grossSalary + " Deductions: " + deductions + " Net Salary: " + netSalary);

    }

}

public class EmployeeSalaryManagement {

    public static void main(String[] args) {

        Employee e1 = new Employee(101, "Dinesh", 40000, "IT");

        Employee e2 = new Employee(102, "Arjun", 30000, "HR");

        e1.displaySalaryReport();

        e2.displaySalaryReport();

    }

}

