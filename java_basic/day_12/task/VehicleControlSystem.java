interface VehicleControl {

    void start();

    void stop();

    void accelerate();

}

class Car implements VehicleControl {

    @Override

    public void start() {

        System.out.println("Car started with ignition key");

    }

    @Override

    public void accelerate() {

        System.out.println("Car is accelerating smoothly");

    }

    @Override

    public void stop() {

        System.out.println("Car stopped using disc brakes");

    }

}

class Bike implements VehicleControl {

    @Override

    public void start() {

        System.out.println("Bike started with self-start button");

    }

    @Override

    public void accelerate() {

        System.out.println("Bike is accelerating rapidly");

    }

    @Override

    public void stop() {

        System.out.println("Bike stopped using hand and foot brakes");

    }

}

class ElectricScooter implements VehicleControl {

    @Override

    public void start() {

        System.out.println("Electric Scooter powered on silently");

    }

    @Override

    public void accelerate() {

        System.out.println("Electric Scooter is accelerating via throttle");

    }

    @Override

    public void stop() {

        System.out.println("Electric Scooter stopped with regenerative braking");

    }

}

public class VehicleControlSystem {

    public static void main(String[] args) {

        VehicleControl v1 = new Car();

        VehicleControl v2 = new Bike();

        VehicleControl v3 = new ElectricScooter();

        v1.start();

        v1.accelerate();

        v1.stop();

        v2.start();

        v2.accelerate();

        v2.stop();

        v3.start();

        v3.accelerate();

        v3.stop();

    }

}

