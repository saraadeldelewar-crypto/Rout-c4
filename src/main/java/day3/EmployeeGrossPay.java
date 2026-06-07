package day3;

import java.util.Scanner;

public class EmployeeGrossPay {
    public static void main(String[] args){
        int hourRate = 15;
        int weeklyWorkingHours = 40;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your weekly working hours: ");

        double empworkingHours = sc.nextDouble();
        while (empworkingHours > weeklyWorkingHours || empworkingHours <=0) {
            System.out.println("Invalid entry. Please enter betwean 1h to 40h");
            System.out.println("Enter your weekly working hours: ");
            empworkingHours = sc.nextDouble();
            break;
        }
        double salary = empworkingHours * hourRate;
        System.out.println("your weekly gross salary is " + salary + "s");


    }


}
