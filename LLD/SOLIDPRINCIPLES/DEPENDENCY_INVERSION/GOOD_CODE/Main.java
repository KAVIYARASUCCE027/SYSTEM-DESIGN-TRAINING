package LLD.SOLIDPRINCIPLES.DEPENDENCY_INVERSION.GOOD_CODE;

interface Engine {
    void start();
}


class PetrolEngine implements Engine {
    @Override
    public void start() {
        System.out.println("Petrol Engine Started");
    }
}


class ElectricEngine implements Engine {
    @Override
    public void start() {
        System.out.println("Electric Engine Started");
    }
}


class Car {
    private Engine engine;

    
    Car(Engine engine) {
        this.engine = engine;
    }

    void drive() {
        engine.start();
        System.out.println("Car is running...");
        System.out.println("---------------------");
    }
}


public class Main {
    public static void main(String[] args) {

        
        Engine petrol = new PetrolEngine();
        Car car1 = new Car(petrol);
        car1.drive();

        
        Engine electric = new ElectricEngine();
        Car car2 = new Car(electric);
        car2.drive();
    }
}
