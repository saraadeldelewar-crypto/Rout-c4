package day3;

import java.util.Scanner;

public class Casher {
    static  void  main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of items :");
        int qantity = sc.nextInt();
        double totalprice = 0;
        for (int i =0; i < qantity; i++)
        {
            System.out.println("Enter the cost of the item: ");
                    double itemPrice = sc.nextDouble();
            totalprice +=itemPrice;
        }
        System.out.println("the total price is:" + totalprice);
    }
}
