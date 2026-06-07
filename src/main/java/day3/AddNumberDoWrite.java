package day3;

import java.util.Scanner;

public class AddNumberDoWrite {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        boolean flag;

        do {
            System.out.println("Enter first number");
            double num1 = sc.nextDouble();

            System.out.println("Enter second number");
            double num2 = sc.nextDouble();

            double sum = num1 + num2;
            System.out.println("the sum is: " + sum);
            System.out.println();

            System.out.println("Do you want to continue? (true/false)");
            flag = sc.nextBoolean();

            if (flag == false) {
                System.out.println("thank you for using this program");
            }

        } while (flag);

        sc.close();
    }
}