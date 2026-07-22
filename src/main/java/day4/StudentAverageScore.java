package day4;
import java.util.Scanner;
public class StudentAverageScore {
    static  void main(String[] args){
        int numberofStudents = 3;
        int numberofCourses = 4;
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < numberofStudents; i++ )
        {
            int total = 0;


            for(int j =1; j < numberofCourses; j++)
            {
                System.out.println("Enter score for course " + (j) + "for student " + (i) );
                double score = sc.nextDouble();
                total += score;
            }
            double averge = total / numberofStudents;
            double average = total / numberofCourses;
            System.out.println("the averge score of student " + (i) +" is " + averge);
        }
    }

}
