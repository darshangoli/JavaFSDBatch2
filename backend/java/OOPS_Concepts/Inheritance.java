package OOPS_Concepts;

class Animal{
    void sound(){
        System.out.println("Animal makes Sound");
    }
}

class Dog extends Animal{
    void barks(){
        System.out.println("Dog barks");
    }
}

class Vehicle{
    void start(){
        System.out.println("vehicle starts");
    }
    void stop(){
        System.out.println("vehicle stops");
    }
}

class Car extends Vehicle{
    void musicSystem(){
        System.out.println("Car has music system");
    }
}

public class Inheritance {
    public static void main(String[] args) {
        // Dog dog = new Dog();
        // dog.barks();
        // dog.sound();

        Car car = new Car();
        car.musicSystem();
        car.start();
        car.stop();
    }
}
