

//Problem: Count the following characters in a given string:
// Alphabets (both uppercase and lowercase)
// Vowels (A, E, I, O, U in both cases)
// Consonants (all English alphabets except vowels)
// Digits (0–9)


import java.util.Scanner;

class Problem 
{
    static int alphabets(String s) 
    {
        int count = 0;
        for (int i = 0; i < s.length(); i++) 
        {
            char ch = s.charAt(i);
            if ((ch >= 'A' && ch <= 'Z') ||
                (ch >= 'a' && ch <= 'z'))
            {
                count++;
            }
        }
        return count;
    }
    static int vowels(String s) 
    {
        int count = 0;
        for (int i = 0; i < s.length(); i++) 
        {
            char ch = Character.toLowerCase(s.charAt(i));
            if (ch == 'a' || ch == 'e' || ch == 'i' ||
                ch == 'o' || ch == 'u') 
            {
                count++;
            }
        }
        return count;
    }
    static int consonants(String s) 
    {
        int count = 0;
        for (int i = 0; i < s.length(); i++) 
        {
            char ch = Character.toLowerCase(s.charAt(i));
            if (ch >= 'a' && ch <= 'z' &&
                ch != 'a' && ch != 'e' &&
                ch != 'i' && ch != 'o' &&
                ch != 'u') 
            {
                count++;
            }
        }
        return count;
    }
    static int digits(String s) {
        int count = 0;

        for (int i = 0; i < s.length(); i++)
        {
            char ch = s.charAt(i);
            if (ch >= '0' && ch <= '9') 
            {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        System.out.println("Alphabets: " + alphabets(s));
        System.out.println("Vowels: " + vowels(s));
        System.out.println("Consonants: " + consonants(s));
        System.out.println("Digits: " + digits(s));

        sc.close();
    }
}
