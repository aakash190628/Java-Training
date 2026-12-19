import java.util.Scanner;
class Switchcase{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        String day = sc.nextLine();
        sc.close();
        // switch-case
        // why?
        // String day="Monday";
        // if(day=="Sunday")
        // {
        //     System.out.println("Leave");
        // }
        // else if(day=="Friday")
        // {
        //     System.out.println("salary day");
        // }
        // else if(day=="Saturday")
        // {
        //     System.out.println("extra salary");
        // }
        // else
        // {
        //     System.out.println("working day");
        // }

        //  or else_we can use switch_case

        switch (day)
        {
            case "Monday":
                System.out.println("work 1");
                break;
            case "Tuesday":
                System.out.println("work 2");
                break;
            case "Wednesday":
                System.out.println("work 3");
                break;
            case "Thursday":
                System.out.println("work 4");
                break;
            case "Friday":
                System.out.println("work 5");
                break;
            case "Saturday":
                System.out.println("leave 1");
                break;
            case "Sunday":
                System.out.println("leave 2");
                break;
            default:
                System.out.println("Invalid day");
                break;
        }
         sc.close();
    }
}