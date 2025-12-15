package LLD.SOLIDPRINCIPLES.DEPENDENCY_INVERSION.BAD_CODE;

// Low-level module (detail)
class PetrolEngine {
    void start() {
        System.out.println("Petrol Engine Started");
    }
}

// High-level module (parent)
class Car {
    private PetrolEngine engine;   // Car depends on PetrolEngine

    Car() {
        // Car creates the engine itself (tight coupling)
        engine = new PetrolEngine();
    }

    void drive() {
        engine.start();            // Directly using PetrolEngine
        System.out.println("Car is running...");
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        Car car = new Car();
        car.drive();
    }
}

