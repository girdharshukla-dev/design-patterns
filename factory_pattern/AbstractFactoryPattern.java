package factory_pattern;

interface Car {
    void start();
}

interface Bike {
    void start();
}

class ElectricCar implements Car {
    public void start() { System.out.println("Electric car starting"); }
}
class ElectricBike implements Bike {
    public void start() { System.out.println("Electric bike starting"); }
}


class PetrolCar implements Car {
    public void start() { System.out.println("Petrol car starting with a vroom"); }
}
class PetrolBike implements Bike {
    public void start() { System.out.println("Petrol bike starting with a kick"); }
}

interface VehicleFactory {
    Car createCar();
    Bike createBike();
}

class ElectricFactory implements VehicleFactory {
    public Car createCar()   { return new ElectricCar(); }
    public Bike createBike() { return new ElectricBike(); }
}
class PetrolFactory implements VehicleFactory {
    public Car createCar()   { return new PetrolCar(); }
    public Bike createBike() { return new PetrolBike(); }
}
enum FuelType { ELECTRIC, PETROL }

class FactoryProvider {
    static VehicleFactory getFactory(FuelType type) {
        return switch (type) {
            case ELECTRIC -> new ElectricFactory();
            case PETROL   -> new PetrolFactory();
        };
    }
}

public class AbstractFactoryPattern {
    public static void main(String[] args) {
        VehicleFactory factory = FactoryProvider.getFactory(FuelType.ELECTRIC);

        factory.createCar().start();
        factory.createBike().start();
    }
}

