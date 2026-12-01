public class Task11 {
    public static void main(String[] args) {
        FullTimeEmployee f=new FullTimeEmployee();
        f.showName();
        f.calculateSalary();
    }
}
abstract class  Employee{
    String name;
    Employee(String name){

    }
    void showName(){
        System.out.println("Employee: " + name);
    }
    abstract void calculateSalary();

}
class FullTimeEmployee extends Employee{
    void  calculateSalary(){
        System.out.println( "Monthly Salary: ₹" + monthlySalary);
    }
    double monthlySalary=2000000;
    FullTimeEmployee(){
        super("dinesh");
    }
    
}
