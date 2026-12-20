package factory_pattern;

interface Vehicle {
    void start();
}

class Car implements Vehicle {
    @Override
    public void start() {
        System.out.println("Car of vehicle type is starting");
    }
}

class Bike implements Vehicle {
    @Override
    public void start() {
        System.out.println("Bike of vehicle type is starting");
    }
}

class Bus implements Vehicle {
    @Override
    public void start() {
        System.out.println("Bus of vehicle type is starting");
    }
}

// this is not type safe
// class VehicleFactory {
//     public static Vehicle getVehicle(String type) {
//         return switch (type){ 
//             case "Car" -> new Car();
//             case "Bike" -> new Bike();
//             case "Bus" -> new Bus();
//             default -> throw new IllegalArgumentException();
//         };
//     }
// }

// this is type safe
enum VehicleType {
    CAR, BIKE, BUS
}

class VehicleFactory {
    public static Vehicle getVehicle(VehicleType type) {
        return switch(type) {
            case VehicleType.CAR -> new Car();
            case VehicleType.BIKE -> new Bike();
            case VehicleType.BUS -> new Bus();
        };
    }
}

public class FactoryPattern {
    public static void main(String[] args) {
        // Vehicle vehicle = VehicleFactory.getVehicle("Bike"); // this is not type safe
        Vehicle vehicle = VehicleFactory.getVehicle(VehicleType.BIKE);
        vehicle.start();
    }
}
