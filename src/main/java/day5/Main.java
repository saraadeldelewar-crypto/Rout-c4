package day5;

public class Main {
    public static void main(String[] args) {
        // mathUtils.add(10, 20); // int version
        // mathUtils.add(10, 20.6); // double version

        Dog dog = new Dog();
        dog.sound();

        Shape[] shapes = {new Circle(), new Square(), new Triangle()};
        for (Shape shape : shapes) {
            shape.draw();
        }
    }
}