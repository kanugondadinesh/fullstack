public class Task20 {
    public static void main(String[] args) {
        Employee e=new Employee(120, "sunil");
        Employee e1=new Employee(110, "shiva","cse");
        e.displayEmployee();
        e1.displayEmployee();
    }
}
class Employee{
        int id;
        String  name;
        String department;
        Employee(int id, String name){
            this.id=id;
            this.name=name;
            department="General";

        }
        Employee(int id, String name, String department){
            this.id=id;
            this.name=name;
            this.department=department;
        }
        void displayEmployee(){
            System.out.println(id);
            System.out.println(name);
            System.out.println(department);
        }
}