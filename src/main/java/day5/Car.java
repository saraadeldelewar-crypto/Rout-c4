package day5;

public class Car extends Vehicle {

    public Car() {
        super("BMW", "Red", "2020");
    }

    public void honk() {
        System.out.println("The car honks: Beep Beep!");
    }

}