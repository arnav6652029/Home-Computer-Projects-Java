import java.util.*;
class Pr2
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int n1,n2,i,j,a,b;
        System.out.println("Well, hello there. I welcome you to this program! Here, I shall tell you whether your two numbers are twin primes or not!");
        System.out.println("Please enter your first number below.");
        n1 = sc.nextInt();
        System.out.println("Pleaase enter your SECOND number below too.");
        n2 = sc.nextInt();
        a = 0;
        b = 0;
        for (i=1;i<=n1;i++)
        {
            if (n1%i==0)
            {
                a += 1;
            }
        }
        for (j=1;j<=n2;j++)
        {
            if (n2%j==0)
            {
                b += 1;
            }
        }
        if (a==2 && b==2 && (n1-n2==2 || n2-n1==2))
        {
            System.out.println("That was a tough one. However, I figured it out. " + n1 + " and " + n2 + " are twin primes!");
        }
        else
        {
            System.out.println("That was a tough one. However, I did not get fooled. " + n1 + " and " + n2 + " are not twin primes!");
        }
    }
}