package day4;

import java.util.Scanner;

class Rectangle {

    Scanner input = new Scanner(System.in);

    public double length;
    public double width;

    protected double calculateArea() {
        System.out.println("Enter length of rectangle");
        length = input.nextDouble();
        System.out.println("Enter width of rectangle");
        width = input.nextDouble();
        double area = length * width;
        System.out.println("The area of the rectangle is " + area);
        return area;
    }
}