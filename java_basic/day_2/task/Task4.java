public class Task4 {
    public static void main(String[] args) {
        Shape s=new Shape();
        Circle c= new Circle();
        Square sq=new Square();
        s.draw();
        sq.draw();
        c.draw();
    }
}
class Shape{
    void draw(){
        System.out.println("drawing a shape📍");
    }

}
class Circle extends Shape{
    void draw(){
        System.out.println("drawing a circle ⭕");
    }
}
class Square extends Shape{
    void draw(){
        System.out.println("drawing a square🟥");
    }
}
