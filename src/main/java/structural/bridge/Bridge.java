package structural.bridge;

// High level part
// abstraction
abstract class Car{
    Engine engine;
    public Car(Engine engine)
    {
        this.engine = engine;
    }

    abstract void drive();
}

// Low level part
// implementation
interface Engine{
    void start();
}

class SUV extends Car{

    public SUV(Engine e)
    {
        super(e);
    }
    @Override
    void drive() {
        engine.start();
        System.out.println("Driving the SUV car");
    }
}

class Sedan extends Car{

    public Sedan(Engine e)
    {
        super(e);
    }
    @Override
    void drive() {
        engine.start();
        System.out.println("Driving the Sedan car");
    }
}

class PetrolEngine implements Engine{

    @Override
    public void start() {
        System.out.println("Petrol Engine is starting with ignition");
    }
}

class ElectricEngine implements Engine{
    @Override
    public void start() {
        System.out.println("Electric engine is starting silently");
    }
}
class DieselEngine implements Engine{

    @Override
    public void start() {
        System.out.println("Diesel Engine is roaring");
    }
}
public class Bridge {
    public static void main(String[] args) {
        Engine electricEngine = new ElectricEngine();
        Engine dieselEngine = new DieselEngine();
        Engine petrolEngine = new PetrolEngine();

        Car mySedan = new Sedan(electricEngine);
        Car yourSedan = new Sedan(dieselEngine);
        Car mySedan2 = new Sedan(petrolEngine);

        mySedan.drive();
        yourSedan.drive();
        mySedan2.drive();
    }
}
