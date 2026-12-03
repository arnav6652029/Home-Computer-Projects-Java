import java.util.*;
class Pr3
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        long n1,i,a;
        System.out.println("Well, hello there. I welcome you to this program! Here, I shall tell you whether your number is perfect or not!");
        System.out.println("Please enter your number below.");
        n1 = sc.nextLong();
        a = 0;
        for (i=1;i<n1;i++)
        {
            if (n1%i==0)
            {
                a = a+i;
            }
        }
        if (a==n1)
        {
            System.out.println("That was a tough one. However, I figured it out. " + n1 + " is a perfect number!");
        }
        else
        {
            System.out.println("That was a tough one. However, I did not get fooled. " + n1 + " is not a perfect number!");
        }
    }
}