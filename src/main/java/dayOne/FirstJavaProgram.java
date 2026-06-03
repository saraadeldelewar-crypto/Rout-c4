package dayOne;

public class FirstJavaProgram {
    public static void main(String[] args) {
    System.out.println("hello big boy!");

    // comment line
    /*
        System.out.println("hello big boy!");

     */
        // Variable
        // Declaration

        // Datatype variableName =value; -> Initialization
        String firstName = "marwa"; // Store text into variable -> String can contain letters,numbers, and special characters
        String X = "10";
        String Y = "15";

        System.out.println(X +Y); //1015 -> concatenation -> combining two strings together

        //Numbers
        //1- int
        int x = 1000;
        int y =2000;
        // System.out.printin(x + y);
        //System.out.printin("sum of x and y is: " , X + y); // probem numer 2
        System.out.println("sum of x and y is: ");
        System.out.println(x + y);

        //2- float
        float f =12.09f;
        System.out.println(f);
        //3- Double
        double d = 55; //55.0
        double l = 55.33; //55.33
        System.out.println(d);
        System.out.println(l);

        String FirstName = "yara";
        String lastName =  "mostafa";
        String fullName = firstName + " " +lastName;
        int age = 19;
        String dat0fBirth = "20/05/2000";
        String job = "Testing Engineer";
        double income = 10.5;
        double tax = income * 0.15;
        double netSalary = income - tax;

        //print
        System.out.println("Hello my name is: " +fullName+
                "\nmy age is: " +age+
                "\nmy job is: " +job+
                "\nmy income is: " + netSalary);

        System.out.println("______________________-_");

        System.out.printf("Hellow my full name is: %s%n"
        + "my age is: %d%n"
        + "my job is: %s%n"
        + "my income is: %f%n",
                fullName, age, job, netSalary);








           }
}
