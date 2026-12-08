class Shape {

    void area() {

        System.out.println("Calculating area");

    }

}

class Circle extends Shape {

    double radius;

    Circle(double r) {

        radius = r;

    }

    @Override

    void area() {

        System.out.println("Circle Area: " + (3.14 * radius * radius));

    }

}

class Rectangle extends Shape {

    double length;

    double breadth;

    Rectangle(double l, double b) {

        length = l;

        breadth = b;

    }

    @Override

    void area() {

        System.out.println("Rectangle Area: " + (length * breadth));

    }

}

class Triangle extends Shape {

    double base;

    double height;

    Triangle(double b, double h) {

        base = b;

        height = h;

    }

    @Override

    void area() {

        System.out.println("Triangle Area: " + (0.5 * base * height));

    }

}

public class ShapeAreaCalculator {

    public static void main(String[] args) {

        Shape s1 = new Circle(5);

        Shape s2 = new Rectangle(4, 6);

        Shape s3 = new Triangle(3, 8);

        s1.area();

        s2.area();

        s3.area();

    }

}

