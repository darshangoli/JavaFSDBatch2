package OOPS_Concepts;

class Calculator{
    int add(int a, int b){
        return a + b;
    }
    int add(int a, int b, int c){
        return a + b + c;
    }
}

class Vehicle1{
    void start(){
        System.out.println("vehicle starts");
    }
    void stop(){
        System.out.println("vehicle stops");
    }
}

class Car1 extends Vehicle1{

    @Override
    void start(){
        System.out.println("Car starts");
    }

    @Override
    void stop(){
        System.out.println("Car stops");
    }

    void musicSystem(){
        System.out.println("Car has music system");
    }
}

public class Polymorphism {
    public static void main(String[] args) {
        // Calculator obj = new Calculator();
        // System.out.println(obj.add(2, 3));

        Car1 car = new Car1();
        car.start();
        car.stop();
        car.musicSystem();
    }
}
