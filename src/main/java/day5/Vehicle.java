package day5;

public class Vehicle {

    /*
     - Create a 'Vehicle' superclass:
       - Fields: 'brand', 'year'
       - Method: 'start()' prints "Vehicle started".
     - Create subclasses:
       - 'Car' adds method 'honk()'.
       - 'Bike' adds method 'ringBell()'.
     - Instantiate both and demonstrate inherited + own methods.
     */

    String brand;
    String color;
    String year;

    public Vehicle(String brand, String color, String year) {
        this.brand = brand;
        this.color = color;
        this.year = year;
        System.out.println("Brand: " + brand + " Color: " + color + " Year: " + year);
    }

    public void start() {
        System.out.println("Vehicle started");
    }

}