public class Task7 {
    public static void main(String[] args) {
        SalesEmployee se=new SalesEmployee();
        se.baseSalary=10000;
        se.bonus=3000;
        System.out.println(se.calculateSalary());
    }
}
class Employee{
    double baseSalary;
    double calculateSalary(){
        return baseSalary;

    }
}
class SalesEmployee extends Employee{
    double bonus ;
    double calculateSalary(){
        return super.calculateSalary() + bonus;
    }

}
