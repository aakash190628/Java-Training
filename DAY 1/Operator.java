class Operator {
    public static void main(String[] args) {
        
        // int a = 10;
        // int value = 20;

        // int 1a = 10;
        // int #a = 20;

        // naming convention

        // camelCase 
        // String userFullName;

        //snake_case
        // String user_full_name;


        //Operators in java

        // Arithimetic operators
        // +,-,/,%,*

        // relational operators || comparison operator
        //  < smaller
        //  > greater
        //  => greater or equal
        // <= smaller or equal
        //  == equal

        // increment and decrement operator
        // preincrement (++p)
        // post increment (p++)

        // predecrement(--p)
        // postdecrement(p--)

        // Scanner sc = new Scanner(System.in);
        //Control Statement
        //1. if
        // System.out.println("Enter Age : ");
        // int age = sc.nextInt();

        // if(age < 18)
        // {
        //     System.out.print("user can't vote");
        // }
        // else
        // {
        //     System.out.println("user can vote");
        // }

        //3. if else if else (ladder if else)

        // String day = "Sunday";

        // if(day == "Friday")
        // {
        //     System.out.println("It is first weekend");
        // }
        // else if(day == "Saturday")
        // {
        //     System.out.println("Second Weekend");
        // }
        // else if(day == "Sunday")
        // {
        //     System.out.println("Last weekend");
        // }
        // else{
        //     System.out.println("Working day");
        // }


        //4. nested if else

            // Voting

        // int age =  25;
        // boolean is_citizen = false;
        
        // if(age >= 18)
        // {
        //     if(is_citizen)
        //     {
        //         System.out.println("User can vote");
        //     }
        //     else
        //     {
        //         System.out.println("Age is valid but user is not citizen");
        //     }
        // }
        // else
        // {
        //     System.out.println("User cannot vote");
        // }



        // loops 
        // for : knows from where to start
        // where to end and how many steps need to take
        // for(int i = 0; i <= 10; i++)
        // {
        //     System.out.print(i+" ");
        // }

        // while : condition based iteration
        // if condition is true it will run otherwise
        // break the iteration

        // int i = 0;
        // while(i <= 10)
        // {
        //     System.out.print(i+" ");
        //     i++;
        // }

        // do while : it runs iteration atleast once
        // without checking condition

        // int j = 11;

        // do { 
        //     System.out.print(j+" ");
        //     j++;
        // } while (j <= 10);


        // for each - array

        //5. break : to break flow of loop or iteration

        // for(int i = 0; i <= 10; i++)
        // {
        //     System.out.print(i+" ");

        //     if(i == 5)
        //     {
        //         break; // break the iteration if condition match
        //     }
        // }
        // System.out.println();
        // //6. continue : to escape further statement or current interation
        // for(int i = 0; i <= 10; i++)
        // {
        //     if(i == 5)
        //         {
        //             continue; // skip the current iteration
        //         }
        //     System.out.print(i+" ");

        // }

        int age = 17;
        boolean driving_liecence = true;

        // AND = && : both condition must be true
        if(age >= 18 && driving_liecence == true)
        {
            System.out.println("User can drive");
        }
        else
        {
            System.out.println("User cannot drive");
        }

        // if one of them is false statement will not execute
        // OR = || 

        if(age >= 18 || driving_liecence == true)
        {
            System.out.println("User can drive");
        }
        else
        {
            System.out.println("User cannot drive");
        }
        // if one of them is true statement will execute

        // NOT = ! 
        // to  invert the condition
        // true to false or false to true

        if(!driving_liecence)
        {
            System.out.println("User can drive");
        }
        else
        {
            System.out.println("User cannot drive");
        }
        // to invert conditon

        

    }
}