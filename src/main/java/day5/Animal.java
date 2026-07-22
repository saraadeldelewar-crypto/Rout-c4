package day5;

public class Animal {

    // Inheritance: allows one class (child/subclass) to acquire the properties and methods of another class (parent/superclass).
    // Java doesn't support multi-inheritances - Single inheritance => in future "Interface"
    // Sub/Child => Reuse parent fields and methods && I can own my fields and methods
    // Access modifiers => only public and protected are inherited, not private

    public void eat() {
        System.out.println("This animal eats food");
    }

    //2 Runtime Polymorphism (Method Overriding) -> Polymorphism

    public void sound() {
        System.out.println("This animal sounds");
    }

    /*
     - Create a parent class 'Shape' with method 'draw()'.
     - Subclasses: 'Circle', 'Square', 'Triangle' each override 'draw()'.
     - Store them in an array Shape[] shapes = {new Circle(), new Square(), new Triangle()};
     - Loop and call 'draw()' -> different output for each.
     */

}