public class Task10 {
    public static void main(String[] args) {
        Circle c= new Circle();
        c.radius=10;
        c.displayMessage();
        System.out.println(c.calculateArea());

    }
}
abstract class Shape{
    abstract double calculateArea();
    void displayMessage(){
        System.out.println("Calculating area of the shape...");
    }
}
class Circle extends Shape{
    double radius;
    double calculateArea(){
        return 3.14 * radius * radius;
    }
}