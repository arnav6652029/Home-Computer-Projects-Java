import java.util.*;
class Pr4
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int n,i,a;
        System.out.println("Well, hello there. I welcome you to this program! Here, I shall tell you whther your number is prime or not!");
        System.out.println("Please enter your number below.");
        n = sc.nextInt();
        a = 0;
        for (i=1;i<=n;i++)
        {
            if (n%i==0)
            {
                a += 1;
            }
        }
        if (a==2)
        {
            System.out.println("That was a tough one. However, I figured it out. " + n + " is a prime number!");
        }
        else
        {
            System.out.println("That was a tough one. However, I did not get fooled. " + n + " is not a prime number!");
        }
    }
}