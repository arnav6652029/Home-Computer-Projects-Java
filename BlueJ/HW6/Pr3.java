import java.util.*;
class Pr3
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int n,i,j,p,s;
        System.out.println("Well, hello there. I welcome you to this program! ");
        System.out.println("Here, I shall tell you whether a number is prime or not.");
        System.out.println("Please enter the number of numbers you want to input below.");
        n = sc.nextInt();
        p = 0;
        for (j=1;j<=n;j++)
        {
            System.out.println(j+". Please enter your number below.");
            s = sc.nextInt();
            for (i=1;i<=s;i++)
            {
                if (s%i==0)
                {
                    p=p+1;
                }
            }
            if (p==2)
            {
                System.out.println(s+" is a prime number!");
            }
            else
            {
                System.out.println(s+" is not a prime number!");
            }
            p=0;
        }
    }
}