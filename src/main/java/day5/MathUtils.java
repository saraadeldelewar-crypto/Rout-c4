package day5;

public class MathUtils {

    //Polymorphism = "Many Forms"

    // It allows the same method name or same interface to represent different underlying behaviors.

    //1- Compile-time Polymorphism (Method Overloading)

    /*
     - Same method name, different parameter lists (different signatures).
     - Decision made at **compile time**.
     */

    // Int version
    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }

}