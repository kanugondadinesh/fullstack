public class Task17 {
    public static void main(String[] args) {
        Car c=new Car();
        c.displayDetails();  
    }
}
class Car{
    String brand;
    int year;
    Car(){
        brand = "Toyota";
        year = 2024;

    }
    public void  displayDetails(){
        System.out.println(brand);
        System.out.println(year);
     }

}