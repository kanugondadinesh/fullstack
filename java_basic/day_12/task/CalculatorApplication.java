class Calculator {

    int add(int a, int b) {

        return a + b;

    }

    int add(int a, int b, int c) {

        return a + b + c;

    }

    double add(double a, double b) {

        return a + b;

    }

    double add(int a, double b) {

        return a + b;

    }

    int multiply(int a, int b) {

        return a * b;

    }

    int multiply(int a, int b, int c) {

        return a * b * c;

    }

    double multiply(double a, double b) {

        return a * b;

    }

    double multiply(int a, double b) {

        return a * b;

    }

}

public class CalculatorApplication {

    public static void main(String[] args) {

        Calculator calc = new Calculator();

        System.out.println("Add 2 ints: " + calc.add(10, 20));

        System.out.println("Add 3 ints: " + calc.add(10, 20, 30));

        System.out.println("Add 2 doubles: " + calc.add(10.5, 20.5));

        System.out.println("Add int and double: " + calc.add(10, 25.5));

        System.out.println("Multiply 2 ints: " + calc.multiply(5, 4));

        System.out.println("Multiply 3 ints: " + calc.multiply(2, 3, 4));

        System.out.println("Multiply 2 doubles: " + calc.multiply(2.5, 4.0));

        System.out.println("Multiply int and double: " + calc.multiply(5, 2.5));

    }

}

