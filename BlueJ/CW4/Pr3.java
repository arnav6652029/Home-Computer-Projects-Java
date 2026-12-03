import java.util.*;
class Pr3
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int y,m,n;
        char ch;
        System.out.println("Well hello there and welcome to this menu-driven program!");
        System.out.println("Please enter a 4-digit year of your choice below.");
        y = sc.nextInt();
        System.out.println("Okay! So, you get two options. Both of them are listed below.");
        System.out.println("1. Check whether your year is a leap year or not! (L)");
        System.out.println("2. Check whether the first and last digits of the year are 2 or not!(T)");
        System.out.println("You can choose between them by entering the magical letters 'L' and 'T' respectively. Make sure to type in CAPS!");
        ch = sc.next().charAt(0);
        switch(ch)
        {
            case 'L':
                if ((y%4==0 && y%100!=0)||(y%400==0)) 
                {
                    System.out.println("I now know that that very special year is a Leap Year!");
                }
                else
                {
                    System.out.println("Sorry/Not sorry, but that year is definetly NOT a Leap Year!");
                }
                break;
            case 'T':
                m = y/1000;
                n = y%10;
                if(m==2 && n==2)
                {
                    System.out.println("Hmm. That year does start with a Two and also ends with a Two!");
                }
                else
                {
                    System.out.println("Hmm. That year does not start with a Two AND end with a Two!");
                }
                break;
            default:
                System.out.println("ERROR! Please enter a valid character next time.");
        }
    }
}