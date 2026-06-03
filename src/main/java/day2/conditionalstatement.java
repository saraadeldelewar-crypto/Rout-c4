package day2;
import java.util.Scanner;

public class conditionalstatement {
    static  void  main(String[] args) {
        //scanner ->allow take inputs from external source

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age, please!");
        int personAge = sc.nextInt();
        System.out.println("your age is " + personAge);
        String status = personAge >= 18 ? "good to vote" : "not good to vote";
        System.out.println("your status is:" + status);
        if (personAge >= 18)
            System.out.println("you are good to vote");
        else
            System.out.println("you are not good to vote");
        //program to check even or odd
        System.out.println("Enter a number to decide even or odd");
        int number = sc.nextInt();
     if (number % 2 == 0) {
            System.out.println("the number" + number + "is even");
    }


        }


    }



