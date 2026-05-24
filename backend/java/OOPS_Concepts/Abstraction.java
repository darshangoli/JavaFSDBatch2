package OOPS_Concepts;

interface Vehicle2{
    void start();
    void stop();
}

abstract class Vehicle3{
    abstract void start();
    abstract void stop();
}

class Car2 extends Vehicle3{

    @Override
    public void start() {
        System.out.println("car starts");
    }

    @Override
    public void stop() {
        System.out.println("car stops");
    }

}
public class Abstraction {
    public static void main(String[] args) {
        Car2 car = new Car2();
        car.start();
        car.stop();
    }
}
