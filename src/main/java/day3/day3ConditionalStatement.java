package day3;

import java.util.Scanner;

public class day3ConditionalStatement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String dayName = "monday";

        switch (dayName) {
            case "monday":
                System.out.println(1);
                break;
            case "tuesday":
                System.out.println(2);
                break;
            case "wednesday":
                System.out.println(3);
                break;
            case "thursday":
                System.out.println(4);
                break;
            case "friday":
                System.out.println(5);
                break;
            case "saturday":
                System.out.println(6);
                break;
            case "sunday":
                System.out.println(7);
                break;
            default:
                System.out.println("invalid input. please enter a valid day name.");
        }

    }
}
