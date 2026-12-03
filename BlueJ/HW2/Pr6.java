import java.util.*;
class Pr6
{
    void main (String args[])
    {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("Hello! Welcome to this program!");
        System.out.println("Now, you just have to enter a number below and I will tell you whether it is divisible by both 3 AND 6 or not.");
        System.out.println("Please enter your number below.");
        n = sc.nextInt();
        if (n%2==0 && n%3==0)
        {
            System.out.println(n+" is divisible by both 3 AND 6!");
        }
        else
        {
            System.out.println(n+" is not divisible by both 3 AND 6.");
        }
    }
}