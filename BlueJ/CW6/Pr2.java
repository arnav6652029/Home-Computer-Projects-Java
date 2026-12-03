import java.util.*;
class Pr2
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int n1,i,a,b,c,d;
        c = 0;
        System.out.println("Well, hello there. I welcome you to this program! Here, I shall tell you whether your number is perfect or not!");
        System.out.println("Please enter the number of numbers you want to input below.");
        d = sc.nextInt();
        for (b=1;b<=d;b++)
        {
            System.out.println(b+". Please enter your number below.");
            n1 = sc.nextInt();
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
                System.out.println(n1 + " is a perfect number!");
            }
            else
            {
                System.out.println(n1 + " is not a perfect number!");
            }
        }
    }
}