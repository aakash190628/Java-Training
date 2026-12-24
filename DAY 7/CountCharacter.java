import java.util.Scanner;

class CountCharacter {

    static void countCharacter(String str)
    {
        int alphabets = 0;
        int digits = 0;
        int vowels = 0;
        int consonents = 0;

        str = str.toLowerCase();

        for(int i = 0; i < str.length(); i++)
        {
            char ch = str.charAt(i);

            if(ch >= 'a' && ch <= 'z')
            {
                alphabets++;

                if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || 
                    ch == 'u')
                    {
                        vowels++;
                    }
                    else
                    {
                        consonents++;
                    }
            }
            else if(ch >= '0' && ch <= '9')
            {
                digits++;
            }
        }

        System.out.println("Alphabets : "+alphabets);
        System.out.println("Vowels : "+vowels);
        System.out.println("Consonents : "+consonents);
        System.out.println("Digits : "+digits);
    }
   
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        String str = sc.nextLine();

        countCharacter(str);

    }    
}