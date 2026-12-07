class Vehicle {

    String vehicleNumber;

    String brand;

    double rentalPricePerDay;

    Vehicle(String number, String b, double price) {

        vehicleNumber = number;

        brand = b;

        rentalPricePerDay = price;

    }

}

class Car extends Vehicle {

    String fuelType;

    Car(String number, String b, double price, String fuel) {

        super(number, b, price);

        fuelType = fuel;

    }

    double calculateRental(int days) {

        return (rentalPricePerDay * days) + 500;

    }

    void displayDetails(int days) {

        System.out.println("Car -> Number: " + vehicleNumber + " Brand: " + brand + " Fuel: " + fuelType + " Rate/Day: " + rentalPricePerDay + " Total (" + days + " days): " + calculateRental(days));

    }

}

class Bike extends Vehicle {

    int engineCC;

    Bike(String number, String b, double price, int cc) {

        super(number, b, price);

        engineCC = cc;

    }

    double calculateRental(int days) {

        return (rentalPricePerDay * days) + 100;

    }

    void displayDetails(int days) {

        System.out.println("Bike -> Number: " + vehicleNumber + " Brand: " + brand + " Engine: " + engineCC + "cc Rate/Day: " + rentalPricePerDay + " Total (" + days + " days): " + calculateRental(days));

    }

}

class Bus extends Vehicle {

    int seatingCapacity;

    Bus(String number, String b, double price, int seats) {

        super(number, b, price);

        seatingCapacity = seats;

    }

    double calculateRental(int days) {

        return (rentalPricePerDay * days) + 1500;

    }

    void displayDetails(int days) {

        System.out.println("Bus -> Number: " + vehicleNumber + " Brand: " + brand + " Seats: " + seatingCapacity + " Rate/Day: " + rentalPricePerDay + " Total (" + days + " days): " + calculateRental(days));

    }

}

public class VehicleRentalSystem {

    public static void main(String[] args) {

        Car c1 = new Car("AP03AB1234", "Honda", 2000, "Petrol");

        Bike b1 = new Bike("AP03CD5678", "Yamaha", 500, 150);

        Bus bus1 = new Bus("AP03EF9012", "Volvo", 5000, 40);

        c1.displayDetails(3);

        b1.displayDetails(3);

        bus1.displayDetails(3);

    }

}

