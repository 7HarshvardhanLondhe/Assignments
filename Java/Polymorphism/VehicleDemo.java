
class Vehicle {
    String model;

    Vehicle(String model) {
        this.model = model;
    }

    void brake() {
        System.out.println("Vehicle is braking");
    }
}

class Bike extends Vehicle {
    Bike(String model) {
        super(model);
    }

    void brake() {
        System.out.println(model + ": Bike brake applied");
    }
}

class Car extends Vehicle {
    Car(String model) {
        super(model);
    }

    void brake() {
        System.out.println(model + ": Car brake applied");
    }
}

class Bus extends Vehicle {
    Bus(String model) {
        super(model);
    }

    void brake() {
        System.out.println(model + ": Bus brake applied");
    }
}

public class VehicleDemo {
    public static void main(String[] args) {

        Vehicle v;

        v = new Bike("Pulsar");
        v.brake();

        v = new Car("Creta");
        v.brake();

        v = new Bus("Volvo");
        v.brake();
    }
}
