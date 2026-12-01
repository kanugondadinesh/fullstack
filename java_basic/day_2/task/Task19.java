public class Task19 {
    public static void main(String[] args) {
        Rectangle r1=new Rectangle();
        Rectangle r2=new Rectangle(2.0);
        Rectangle r3=new Rectangle(3,5);
        r1.calculateArea();
        r2.calculateArea();
        r3.calculateArea();


        
    }
}
class Rectangle{
    double length;
    double width;
     Rectangle(){
        length = 1.0;
        width = 1.0;
    }
     Rectangle(double s)
    {
        length = s;
        width =s;
    }

     Rectangle(double l, double s){
        length = l;
        width =s;
    }
    void calculateArea(){
        System.out.println("Area: " + (length * width));
    }
}