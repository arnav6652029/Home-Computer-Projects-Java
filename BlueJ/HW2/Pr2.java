import java.util.*;
class Pr2
{
    void main (String args[])
    {
        Scanner sc = new Scanner(System.in);
        double n;
        System.out.println("Hello there and welcome to this program!");
        System.out.println("Here, you will enter a number and I can tell you if it even AND positive, or not.");
        System.out.println("Please enter your number below.");
        n = sc.nextDouble();
        if (n>0)
        {
             if (n%2==0)
            {
                System.out.println(n+" is positive AND even! Wow!");
            }
            else
            {
                System.out.println("Oohh "+n+" is not positive AND even!!");
            }
        }
        else
        {
            System.out.println("Oohh "+n+" is not positive AND even!!");
        }
    }
}