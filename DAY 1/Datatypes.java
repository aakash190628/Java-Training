
import java.util.Scanner;

class DataTypes
{
    public static void main(String[] args) {
        
           //Data types in java
        //    byte - 1 byte - 8 bits
        //    from -127 to  128
        //    char - 2 byte - 16 bits
        //    int - 4 byte - 32 bits
        //    float - 4 byte - 32 bits
        //    long - 8 byte - 64 bits
        //    double - 8 byte - 64 bits
        //    String  - not defined

           //variable : it is a container 
            //  which store some values
            // byte a = 20;
            // char ch = 'A';
            // int x = 28;
            // float f = 3.14f;
            // long l = 93812938;
            // double d = 78.312313;
            // String str = "Java";

            Scanner sc = new Scanner(System.in);
            
            // System.out.println("Enter a : ");
            // int a = sc.nextInt();
            // System.out.println("Enter b : ");
            // int b = sc.nextInt();

            // System.out.println("Sum : "+(a+b));


            System.out.print("Enter Name : ");
            String name = sc.nextLine();

            System.out.println("Enter age : ");
            int age = sc.nextInt();

            System.out.println("CGPA : ");
            float cgpa = sc.nextFloat();

            System.out.println("Grade : ");
            String grade = sc.next();

            System.out.println("Student Details");

            System.out.println("Name : "+name+"\nAge : "+age+"\nCGPA : "+cgpa+"\nGrade : "+grade);

            sc.close();
    }
}